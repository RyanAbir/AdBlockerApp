package com.example.ad_blocker_app

import android.content.Intent
import android.net.VpnService
import android.os.Bundle
import android.view.View
import android.view.animation.Animation
import android.view.animation.AnimationUtils
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import com.example.ad_blocker_app.databinding.ActivityMainBinding
import com.google.android.material.color.MaterialColors
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var pulseAnimation: Animation? = null

    private val vpnPermissionLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == RESULT_OK) {
            startVpnService()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        pulseAnimation = AnimationUtils.loadAnimation(this, R.anim.pulse)

        setupListeners()
        observeVpnState()
    }

    private fun setupListeners() {
        binding.powerButtonContainer.setOnClickListener {
            if (MyVpnService.vpnRunningState.value) {
                stopVpnService()
            } else {
                prepareVpn()
            }
        }

        binding.settingsBtn.setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }
    }

    private fun observeVpnState() {
        lifecycleScope.launch {
            MyVpnService.vpnRunningState.collect { isRunning ->
                updateUi(isRunning)
            }
        }
    }

    private fun prepareVpn() {
        val prepareIntent = VpnService.prepare(this)
        if (prepareIntent != null) {
            vpnPermissionLauncher.launch(prepareIntent)
        } else {
            startVpnService()
        }
    }

    private fun startVpnService() {
        val intent = Intent(this, MyVpnService::class.java)
        ContextCompat.startForegroundService(this, intent)
    }

    private fun stopVpnService() {
        val intent = Intent(this, MyVpnService::class.java).apply {
            action = "STOP"
        }
        startService(intent)
    }

    private fun updateUi(isRunning: Boolean) {
        if (isRunning) {
            binding.statusText.text = getString(R.string.status_active)
            
            // Active state colors
            val activeColor = MaterialColors.getColor(binding.root, com.google.android.material.R.attr.colorPrimaryContainer)
            val activeTextColor = MaterialColors.getColor(binding.root, com.google.android.material.R.attr.colorOnPrimaryContainer)
            
            binding.statusCard.setCardBackgroundColor(activeColor)
            binding.statusText.setTextColor(activeTextColor)

            // Start Animation
            binding.powerButtonContainer.setBackgroundResource(R.drawable.bg_power_button_on)
            binding.powerIcon.setColorFilter(ContextCompat.getColor(this, android.R.color.white))
            binding.powerButtonContainer.startAnimation(pulseAnimation)

        } else {
            binding.statusText.text = getString(R.string.status_inactive)
            
            // Inactive state colors
            val inactiveColor = MaterialColors.getColor(binding.root, com.google.android.material.R.attr.colorSurfaceVariant)
            val inactiveTextColor = MaterialColors.getColor(binding.root, com.google.android.material.R.attr.colorOnSurfaceVariant)
            
            binding.statusCard.setCardBackgroundColor(inactiveColor)
            binding.statusText.setTextColor(inactiveTextColor)

            // Stop Animation
            binding.powerButtonContainer.clearAnimation()
            binding.powerButtonContainer.setBackgroundResource(R.drawable.bg_power_button_off)
            val iconColor = MaterialColors.getColor(binding.root, com.google.android.material.R.attr.colorOnSurfaceVariant)
            binding.powerIcon.setColorFilter(iconColor)
        }
    }
}
