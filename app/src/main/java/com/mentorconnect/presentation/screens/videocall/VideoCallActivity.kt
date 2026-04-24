package com.mentorconnect.presentation.screens.videocall

import android.Manifest
import android.annotation.SuppressLint
import android.content.pm.PackageManager
import android.os.Bundle
import android.webkit.*
import android.widget.FrameLayout
import androidx.activity.ComponentActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat

/**
 * Standalone Activity for Jitsi Meet video calls via WebView.
 * Uses the public meet.jit.si server (free, no account needed).
 *
 * Launch with:
 *   intent.putExtra("ROOM_ID", roomId)
 *   intent.putExtra("DISPLAY_NAME", userName)
 */
class VideoCallActivity : ComponentActivity() {

    private lateinit var webView: WebView

    companion object {
        const val EXTRA_ROOM_ID = "ROOM_ID"
        const val EXTRA_DISPLAY_NAME = "DISPLAY_NAME"
        private const val PERMISSION_REQUEST_CODE = 1001
    }

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val roomId = intent.getStringExtra(EXTRA_ROOM_ID) ?: "mentorconnect-default"
        val displayName = intent.getStringExtra(EXTRA_DISPLAY_NAME) ?: "User"

        // Request permissions if needed
        val permissions = arrayOf(
            Manifest.permission.CAMERA,
            Manifest.permission.RECORD_AUDIO,
            Manifest.permission.MODIFY_AUDIO_SETTINGS
        )
        val missing = permissions.filter {
            ContextCompat.checkSelfPermission(this, it) != PackageManager.PERMISSION_GRANTED
        }
        if (missing.isNotEmpty()) {
            ActivityCompat.requestPermissions(this, missing.toTypedArray(), PERMISSION_REQUEST_CODE)
        }

        webView = WebView(this).apply {
            layoutParams = FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT
            )

            settings.javaScriptEnabled = true
            settings.mediaPlaybackRequiresUserGesture = false
            settings.domStorageEnabled = true
            settings.databaseEnabled = true
            settings.allowContentAccess = true
            settings.allowFileAccess = true

            webChromeClient = object : WebChromeClient() {
                override fun onPermissionRequest(request: PermissionRequest?) {
                    request?.grant(request.resources)
                }
            }

            webViewClient = WebViewClient()
        }

        setContentView(webView)

        // Build Jitsi URL with config params
        val url = buildString {
            append("https://meet.jit.si/$roomId")
            append("#config.prejoinPageEnabled=false")
            append("&config.startWithAudioMuted=false")
            append("&config.startWithVideoMuted=false")
            append("&config.disableDeepLinking=true")
            append("&userInfo.displayName=$displayName")
        }
        webView.loadUrl(url)
    }

    @Deprecated("Deprecated in Java")
    override fun onBackPressed() {
        if (webView.canGoBack()) {
            webView.goBack()
        } else {
            super.onBackPressed()
        }
    }

    override fun onDestroy() {
        webView.destroy()
        super.onDestroy()
    }
}
