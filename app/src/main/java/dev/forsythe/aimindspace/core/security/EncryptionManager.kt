package dev.forsythe.aimindspace.core.security

import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import android.util.Base64
import timber.log.Timber
import java.security.KeyStore
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec

private const val TAG = "EncryptionManager"

object EncryptionManager {
    private const val KEYSTORE_ALIAS = "APP_ENCRYPTION_KEY"

    private fun getEncryptionKey(): SecretKey {
        val keystore = KeyStore.getInstance("AndroidKeyStore").apply { load(null) }

        if (keystore.containsAlias(KEYSTORE_ALIAS).not()) {
            val keyGen =
                KeyGenerator.getInstance(KeyProperties.KEY_ALGORITHM_AES, "AndroidKeyStore")
            keyGen.init(
                    KeyGenParameterSpec.Builder(
                            KEYSTORE_ALIAS,
                            KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT
                    ).setBlockModes(KeyProperties.BLOCK_MODE_GCM)
                        .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE).build()
            )
            keyGen.generateKey()
        }
        return keystore.getKey(KEYSTORE_ALIAS, null) as SecretKey
    }


    fun encrypt(value: String): String {
        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        cipher.init(Cipher.ENCRYPT_MODE, getEncryptionKey())

        val encrypted = cipher.doFinal(value.toByteArray(Charsets.UTF_8))

        val ivString = Base64.encodeToString(cipher.iv, Base64.NO_WRAP)
        val dataString = Base64.encodeToString(encrypted, Base64.NO_WRAP)

        Timber.tag(TAG).i("Encryption successful")

        return "$ivString:$dataString"

    }

    fun decrypt(encryptedValue: String): String? {
        //Split the string back into the IV and the encrypted data
        return try {
            val parts = encryptedValue.split(":")

            if (parts.size != 2) {
                throw IllegalArgumentException("Invalid encrypted string format")
            }

            val ivString = parts[0]
            val dataString = parts[1]

            val iv = Base64.decode(ivString, Base64.NO_WRAP)
            val encryptedData = Base64.decode(dataString, Base64.NO_WRAP)

            val cipher = Cipher.getInstance("AES/GCM/NoPadding")

            // GCM requires both the IV and the authentication tag length (128 bits is standard)
            val spec = GCMParameterSpec(128, iv)
            cipher.init(Cipher.DECRYPT_MODE, getEncryptionKey(), spec)

            val decryptedBytes = cipher.doFinal(encryptedData)

            Timber.tag(TAG).i("Decryption successful")

            String(decryptedBytes, Charsets.UTF_8)
        } catch (e : Exception) {
            Timber.tag(TAG).e(e, "Decryption failed")
            null
        }
    }

}