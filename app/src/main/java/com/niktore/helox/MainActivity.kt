package com.niktore.helox

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.google.android.material.tabs.TabLayoutMediator
import com.niktore.helox.databinding.ActivityMainV2Binding
import com.niktore.helox.ui.StopwatchFragment
import com.niktore.helox.ui.TimerFragment

class MainActivity : AppCompatActivity() {
    private lateinit var binding: com.niktore.helox.databinding.ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = com.niktore.helox.databinding.ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val adapter = object : FragmentStateAdapter(this) {
            override fun getItemCount(): Int = 2
            override fun createFragment(position: Int): Fragment {
                return when (position) {
                    0 -> StopwatchFragment()
                    else -> TimerFragment()
                }
            }
        }

        binding.viewPager.adapter = adapter

        TabLayoutMediator(binding.tabLayout, binding.viewPager) { tab, position ->
            tab.text = when (position) {
                0 -> "Stopwatch"
                else -> "Timer"
            }
        }.attach()
    }
}
