package com.niktore.helox.ui

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import com.niktore.helox.databinding.FragmentStopwatchBinding

class StopwatchFragment : Fragment() {
    private var _binding: FragmentStopwatchBinding? = null
    private val binding get() = _binding!!

    private var isRunning = false
    private var elapsedTimeMillis = 0L
    private val handler = Handler(Looper.getMainLooper())
    private val laps = mutableListOf<String>()
    private lateinit var lapAdapter: ArrayAdapter<String>

    private val updateRunnable = object : Runnable {
        override fun run() {
            if (isRunning) {
                elapsedTimeMillis += 10
                updateDisplay()
                handler.postDelayed(this, 10)
            }
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?):
            View {
        _binding = FragmentStopwatchBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        lapAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_list_item_1, laps)
        binding.listLaps.adapter = lapAdapter

        binding.btnStartStopwatch.setOnClickListener {
            if (isRunning) {
                pauseStopwatch()
            } else {
                startStopwatch()
            }
        }

        binding.btnResetStopwatch.setOnClickListener {
            resetStopwatch()
        }

        binding.btnLapStopwatch.setOnClickListener {
            if (isRunning) {
                addLap()
            }
        }

        updateDisplay()
    }

    private fun startStopwatch() {
        isRunning = true
        binding.btnStartStopwatch.text = "Pause"
        handler.post(updateRunnable)
    }

    private fun pauseStopwatch() {
        isRunning = false
        binding.btnStartStopwatch.text = "Start"
        handler.removeCallbacks(updateRunnable)
    }

    private fun resetStopwatch() {
        pauseStopwatch()
        elapsedTimeMillis = 0L
        laps.clear()
        lapAdapter.notifyDataSetChanged()
        updateDisplay()
    }

    private fun addLap() {
        laps.add(0, formatTime(elapsedTimeMillis))
        lapAdapter.notifyDataSetChanged()
    }

    private fun updateDisplay() {
        binding.tvStopwatchTime.text = formatTime(elapsedTimeMillis)
    }

    private fun formatTime(millis: Long): String {
        val m = (millis / 1000) / 60
        val s = (millis / 1000) % 60
        val ms = (millis % 1000) / 10
        return String.format("%02d:%02d:%02d", m, s, ms)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        handler.removeCallbacks(updateRunnable)
        _binding = null
    }
}
