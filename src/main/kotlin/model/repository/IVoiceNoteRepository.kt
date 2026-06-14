package com.eternalfairy.model.repository

import com.eternalfairy.model.data.VoiceNote
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

interface IVoiceNoteRepository {
    @OptIn(ExperimentalUuidApi::class)
    suspend fun deleteVoiceNote(id: Uuid): Boolean

    @OptIn(ExperimentalUuidApi::class)
    suspend fun getVoiceNote(id: Uuid): VoiceNote?

    suspend fun insertVoiceNote(voiceNote: VoiceNote)
}