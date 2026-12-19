/*
 * Copyright (C) 2025  Linked Ideal LLC.[https://linked-ideal.com/]
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Affero General Public License as
 * published by the Free Software Foundation, either version 3 of the
 * License, or (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Affero General Public License for more details.
 *
 * You should have received a copy of the GNU Affero General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */

package com.ideal.linked.toposoid.common.security

import java.nio.file.{Files, Paths}
import java.nio.charset.StandardCharsets
import java.security.KeyFactory
import java.security.spec.{MGF1ParameterSpec, PKCS8EncodedKeySpec, X509EncodedKeySpec}
import java.util.Base64
import javax.crypto.Cipher
import javax.crypto.spec.{OAEPParameterSpec, PSource}

object RsaUtils {
    def decrypt(token:String): String = {
        // 1. 秘密鍵の読み込み
        val pem = new String(Files.readAllBytes(Paths.get("private_key.pem")), StandardCharsets.UTF_8)
        val base64Key = pem
        .replace("-----BEGIN PRIVATE KEY-----", "")
        .replace("-----END PRIVATE KEY-----", "")
        .replaceAll("\\s", "")

        val keySpec = new PKCS8EncodedKeySpec(Base64.getDecoder.decode(base64Key))
        val privateKey = KeyFactory.getInstance("RSA").generatePrivate(keySpec)

        // 2. Base64文字列の読み込み（ファイルやHTTPリクエストボディなどから取得）
        //val encryptedBase64 = new String(Files.readAllBytes(Paths.get("encrypted.b64")), StandardCharsets.UTF_8).trim
        val encryptedBase64 = token
        // 改行が含まれる可能性がある場合は、Base64.getMimeDecoder を使うと安全
        val encryptedBytes = Base64.getDecoder.decode(encryptedBase64)

        // 3. 復号処理
        val oaepParams = new OAEPParameterSpec(
        "SHA-256",
        "MGF1",
        MGF1ParameterSpec.SHA256,
        PSource.PSpecified.DEFAULT
        )
        val cipher = Cipher.getInstance("RSA/ECB/OAEPPadding")
        cipher.init(Cipher.DECRYPT_MODE, privateKey, oaepParams)

        val decryptedBytes = cipher.doFinal(encryptedBytes)
        new String(decryptedBytes, StandardCharsets.UTF_8)
    }

    def encrypt(token:String): String = {
        // 1. 公開鍵（PEM形式）の読み込み
        val pem = new String(Files.readAllBytes(Paths.get("public_key.pem")), StandardCharsets.UTF_8)
        val base64Key = pem
        .replace("-----BEGIN PUBLIC KEY-----", "")
        .replace("-----END PUBLIC KEY-----", "")
        .replaceAll("\\s", "")

        val keySpec = new X509EncodedKeySpec(Base64.getDecoder.decode(base64Key))
        val publicKey = KeyFactory.getInstance("RSA").generatePublic(keySpec)

        // 2. 暗号化パラメータの設定（OpenSSLの oaep + sha256 + mgf1:sha256 と一致）
        val oaepParams = new OAEPParameterSpec(
        "SHA-256",
        "MGF1",
        MGF1ParameterSpec.SHA256,
        PSource.PSpecified.DEFAULT
        )
        val cipher = Cipher.getInstance("RSA/ECB/OAEPPadding")
        cipher.init(Cipher.ENCRYPT_MODE, publicKey, oaepParams)

        // 3. 暗号化とBase64エンコード（改行なし1行）    
        val encryptedBytes = cipher.doFinal(token.getBytes(StandardCharsets.UTF_8))
        Base64.getEncoder.encodeToString(encryptedBytes)

    }

}
