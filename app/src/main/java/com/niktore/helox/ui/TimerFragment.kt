package com.niktore.helox.ui

import android.os.Bundle
import android.os.CountDownTimer
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.niktore.helox.databinding.FragmentTimerBinding

class TimerFragment : Fragment() {
    private var _binding: FragmentTimerBinding? = null
    private val binding get() = _binding!!

    private var countDownTimer: CountDownTimer? = null
    private var totalTimeInMillis = 0L
    private var timeLeftInMillis = 0L
    private var isRunning = false

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?):
            View {
        _binding = FragmentTimerBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnStartTimer.setOnClickListener {
            if (isRunning) {
                pauseTimer()
            } else {
                if (timeLeftInMillis > 0) {
                    startTimer(timeLeftInMillis)
                } else {
                    val h = binding.etHours.text.toString().toLongOrNull() ?: 0L
                    val m = binding.etMinutes.text.toString().toLongOrNull() ?: 0L
                    val s = binding.etSeconds.text.toString().toLongOrNull() ?: 0L

                    totalTimeInMillis = ((h * 3600) + (m * 60) + s) * 1000
                    if (totalTimeInMillis <= 0) {
                        Toast.makeText(requireContext(), "Please enter a valid time", Toast.LENGTH_SHORT).show()
                        return@setOnClickListener
                    }
                    startTimer(totalTimeInMillis)
                }
            }
        }

        binding.btnResetTimer.setOnClickListener {
            resetTimer()
        }
    }

    private fun startTimer(millisInFuture: Long) {
        countDownTimer?.cancel()
        countDownTimer = object : CountDownTimer(millisInFuture, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                timeLeftInMillis = millisUntilFinished
                updateTimerDisplay(millisUntilFinished)
            }

            override fun onFinish() {
                isRunning = false
                timeLeftInMillis = 0
                updateTimerDisplay(0)
                binding.btnStartTimer.text = "Start"
                binding.layoutTimerInput.visibility = View.VISIBLE
                binding.tvTimerDisplay.visibility = View.GONE
                Toast.makeText(requireContext(), "Time's up!", Toast.LENGTH_LONG).show()
            }
        }.start()

        isRunning = true
        binding.btnStartTimer.text = "Pause"
        binding.layoutTimerInput.visibility = View.GONE
        binding.tvTimerDisplay.visibility = View.VISIBLE
    }

    private fun pauseTimer() {
        countDownTimer?.cancel()
        isRunning = false
        binding.btnStartTimer.text = "Resume"
    }

    private fun resetTimer() {
        countDownTimer?.cancel()
        isRunning = false
        timeLeftInMillis = 0
        binding.btnStartTimer.text = "Start"
        binding.layoutTimerInput.visibility = View.VISIBLE
        binding.tvTimerDisplay.visibility = View.GONE
        binding.etHours.setText("")
        binding.etMinutes.setText("")
        binding.etSeconds.setText("")
    }

    private fun updateTimerDisplay(millis: Long) {
        val hours = (millis / 1000) / 3600
        val minutes = ((millis / 1000) % 3600) / 60
        val seconds = (millis / 1000) % 60
        binding.tvTimerDisplay.text = String.format("%02d:%02d:%02d", hours, minutes, seconds)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        countDownTimer?.cancel()
        _binding = null
    }
}
