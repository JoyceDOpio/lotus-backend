package com.eternalfairy.server.security.hashing

interface HashingService {
    // Make the password entered by a user unreadable
    fun generateSaltedHash(value: String, saltLength: Int = 32): SaltedHash

    fun verify(value: String, saltedHash: SaltedHash): Boolean
}