package com.shamana.taptosharenfc.nfc

import android.nfc.NdefMessage
import android.nfc.NdefRecord
import android.nfc.Tag
import android.nfc.tech.Ndef

class NfcWriter {

    fun writeUrlToTag(tag: Tag, url: String): Boolean {
        return try {
            val uriRecord = NdefRecord.createUri(url)
            val ndefMessage = NdefMessage(arrayOf(uriRecord))

            val ndef = Ndef.get(tag) ?: return false
            ndef.connect()
            ndef.writeNdefMessage(ndefMessage)
            ndef.close()

            true
        } catch (e: Exception) {
            false
        }
    }
}
