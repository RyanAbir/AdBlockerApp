package com.example.ad_blocker_app

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import com.example.ad_blocker_app.databinding.ActivitySettingsBinding

class SettingsActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySettingsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySettingsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupPreferences()
        setupActions()
        displayVersion()
    }

    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }
    }

    private fun setupPreferences() {
        val sharedPrefs = getSharedPreferences("AppPrefs", MODE_PRIVATE)

        // Auto Start Switch
        binding.autoStartSwitch.isChecked = sharedPrefs.getBoolean("auto_start", false)
        binding.autoStartSwitch.setOnCheckedChangeListener { _, isChecked ->
            sharedPrefs.edit().putBoolean("auto_start", isChecked).apply()
        }

        // Enable Logs Switch
        binding.enableLogsSwitch.isChecked = sharedPrefs.getBoolean("enable_logs", false)
        binding.enableLogsSwitch.setOnCheckedChangeListener { _, isChecked ->
            sharedPrefs.edit().putBoolean("enable_logs", isChecked).apply()
        }

        // Dark Mode Switch
        val isDarkMode = sharedPrefs.getBoolean("dark_mode", false)
        binding.darkModeSwitch.isChecked = isDarkMode
        binding.darkModeSwitch.setOnCheckedChangeListener { _, isChecked ->
            sharedPrefs.edit().putBoolean("dark_mode", isChecked).apply()
            applyTheme(isChecked)
        }
    }

    private fun setupActions() {
        // View Logs Button
        binding.viewLogsBtn.setOnClickListener {
            // For now, we can just show a toast or open a log viewer activity
            // Intent to open log viewer (placeholder)
        }

        // GitHub Button
        binding.githubBtn.setOnClickListener {
            val url = "https://github.com/RyanAbir/AdBlockerApp"
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            startActivity(intent)
        }
    }

    private fun displayVersion() {
        try {
            val pInfo = packageManager.getPackageInfo(packageName, 0)
            val version = pInfo.versionName
            binding.versionText.text = getString(R.string.app_version, version)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun applyTheme(isDark: Boolean) {
        if (isDark) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        }
    }
}
