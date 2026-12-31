package com.kbyai.idcardrecognition

import android.content.Intent
import android.graphics.Bitmap
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.kbyai.idsdk.IDSDK
import org.json.JSONObject
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    companion object {
        private val SELECT_PHOTO_REQUEST_CODE = 1
        private val IDCARD_RECOGNITION_REQUEST_CODE = 2
        var sdkReady = false
            private set

        fun markSdkReady(ready: Boolean) {
            sdkReady = ready
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        var ret = IDSDK.setActivation(
            "idy/1VVwr2nxWXmKQjGAb6TmyKvKk5pebqkrlLAijx+Qaeiyw5iJbEL3THoKJqhiWSWvSmFqPuqR\n" +
                    "psZvoD0ADNjafcQTeIBqBuiEBbkXa5u26y1+wQObwvsZywwoX6qMi4MHk3apehQ0R8LFJ7ZO62E3\n" +
                    "oRGOjMSctTKitW76i1rHLnoRWXbxBMmj/q/f9jU4xpgZcm3h5r36Vy5+AU7ikUmD6FJSSuUZoGZw\n" +
                    "W2Yb1P874ofsNQWpl/Htr8fmH9QLFsP8LLRXTD7bnY/CZcu6uDLkSxPS/JSSL9g2172+558ijkyo\n" +
                    "v6Y+AGFnv3jenFDf8CLqtowKttvfXDPoCMlbdg=="
        )
        if(ret  == IDSDK.SDK_SUCCESS) {
            ret = IDSDK.init(this)
        }
        markSdkReady(ret == IDSDK.SDK_SUCCESS)
        Log.e("IDSDK", "activation/init ret=$ret ready=$sdkReady")
        showSdkWarning(ret)

        findViewById<Button>(R.id.btnCamera).setOnClickListener {
            if (!ensureSdkReady()) {
                return@setOnClickListener
            }
            startActivityForResult(Intent(this, CameraActivityKt::class.java), IDCARD_RECOGNITION_REQUEST_CODE)
        }

        findViewById<Button>(R.id.btnGallery).setOnClickListener {
            if (!ensureSdkReady()) {
                return@setOnClickListener
            }
            val intent = Intent()
            intent.setType("image/*")
            intent.setAction(Intent.ACTION_PICK)
            startActivityForResult(Intent.createChooser(intent, "Select Picture"), SELECT_PHOTO_REQUEST_CODE)
        }

        findViewById<Button>(R.id.buttonAbout).setOnClickListener {
            startActivity(Intent(this, AboutActivity::class.java))
        }
    }

    private fun showSdkWarning(ret: Int) {
        val warningView = findViewById<TextView>(R.id.textWarning)
        if (ret == IDSDK.SDK_SUCCESS) {
            warningView.visibility = View.GONE
            return
        }

        warningView.visibility = View.VISIBLE
        warningView.text = when (ret) {
            IDSDK.SDK_LICENSE_KEY_ERROR -> getString(R.string.sdk_invalid_license)
            IDSDK.SDK_LICENSE_APPID_ERROR -> getString(R.string.sdk_invalid_app_id)
            IDSDK.SDK_LICENSE_EXPIRED -> getString(R.string.sdk_license_expired)
            IDSDK.SDK_NO_ACTIVATED -> getString(R.string.sdk_not_activated)
            IDSDK.SDK_INIT_ERROR -> getString(R.string.sdk_init_error)
            else -> getString(R.string.sdk_not_ready)
        }
    }

    private fun ensureSdkReady(): Boolean {
        if (sdkReady) {
            return true
        }
        Toast.makeText(this, getString(R.string.sdk_not_ready), Toast.LENGTH_LONG).show()
        return false
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {

        if (requestCode == SELECT_PHOTO_REQUEST_CODE && resultCode == RESULT_OK) {
            try {
                var bitmap: Bitmap = Utils.getCorrectlyOrientedImage(this, data?.data!!)
                val result = IDSDK.idcardRecognition(bitmap)
                if(result != null) {
                    var jsonResult = JSONObject(result)
                    if(jsonResult.get(getString(R.string.documentName)) != "Unknown") {
                        ResultActivity.resultString = result

                        val intent = Intent(this, ResultActivity::class.java)
                        startActivity(intent)
                    } else {
                        Toast.makeText(this, "Failed to recognition!", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    Toast.makeText(this, "Failed to recognition!", Toast.LENGTH_SHORT).show()
                }
            } catch (e: java.lang.Exception) {
                //handle exception
                e.printStackTrace()
            }
        }
    }
}
