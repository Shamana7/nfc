package com.shamana.taptosharenfc

import android.app.PendingIntent
import android.content.Intent
import android.content.IntentFilter
import android.nfc.NfcAdapter
import android.nfc.Tag
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.shamana.taptosharenfc.nfc.NfcWriter
import com.shamana.taptosharenfc.ui.MainScreen
import com.shamana.taptosharenfc.ui.MainViewModel
import com.shamana.taptosharenfc.ui.UiState
import com.shamana.taptosharenfc.ui.theme.TapToShareNFCTheme

class MainActivity : ComponentActivity() {

    private var nfcAdapter: NfcAdapter? = null
    private lateinit var pendingIntent: PendingIntent
    private lateinit var intentFilters: Array<IntentFilter>

    private val viewModel by viewModels<MainViewModel>()
    private val nfcWriter = NfcWriter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        nfcAdapter = NfcAdapter.getDefaultAdapter(this)

        if (nfcAdapter == null) {
            viewModel.setNfcUnsupported()
        }

        pendingIntent = PendingIntent.getActivity(
            this,
            0,
            Intent(this, javaClass).addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP),
            PendingIntent.FLAG_MUTABLE
        )

        intentFilters = arrayOf(
            IntentFilter(NfcAdapter.ACTION_TAG_DISCOVERED)
        )

        setContent {
            TapToShareNFCTheme {
                MainScreen(viewModel)
            }
        }
    }

    override fun onResume() {
        super.onResume()
        nfcAdapter?.enableForegroundDispatch(
            this,
            pendingIntent,
            intentFilters,
            null
        )
    }

    override fun onPause() {
        super.onPause()
        nfcAdapter?.disableForegroundDispatch(this)
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)

        val tag = intent.getParcelableExtra<Tag>(NfcAdapter.EXTRA_TAG)
        val state = viewModel.uiState

        if (tag != null && state is UiState.WaitingForTag) {
            val success = nfcWriter.writeUrlToTag(tag, state.url)
            if (success) {
                viewModel.onWriteSuccess()
            } else {
                viewModel.onError("Failed to write NFC tag")
            }
        }
    }
}
