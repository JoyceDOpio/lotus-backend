package domain.voiceNote

import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

interface IVoiceNoteRepository {
    @OptIn(ExperimentalUuidApi::class)
    suspend fun addVoiceNote(userIdValue: Uuid, voiceNote: VoiceNote)

    @OptIn(ExperimentalUuidApi::class)
    suspend fun deleteVoiceNote(userId: Uuid, id: Uuid): Boolean

    @OptIn(ExperimentalUuidApi::class)
    suspend fun getVoiceNote(userId: Uuid, id: Uuid): VoiceNote?
}