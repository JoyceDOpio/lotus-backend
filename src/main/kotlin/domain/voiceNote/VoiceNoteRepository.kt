package domain.voiceNote

import db.VoiceNoteDAO
import db.VoiceNoteTable
import db.voiceNoteDaoToModel
import db.withTransaction
import org.jetbrains.exposed.v1.core.and
import org.jetbrains.exposed.v1.core.eq
import org.jetbrains.exposed.v1.jdbc.deleteWhere
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

class VoiceNoteRepository: IVoiceNoteRepository {
    @OptIn(ExperimentalUuidApi::class)
    override suspend fun addVoiceNote(userIdValue: Uuid, voiceNote: VoiceNote): Unit = withTransaction {
        VoiceNoteDAO.new(voiceNote.id) {
            userId = userIdValue
            uri = voiceNote.uri
            duration = voiceNote.duration
            recordedAt = voiceNote.recordedAt
            activityId = voiceNote.activityId
        }
    }

    @OptIn(ExperimentalUuidApi::class)
    override suspend fun deleteVoiceNote(userId: Uuid, id: Uuid): Boolean = withTransaction {
        val rowsDeleted = VoiceNoteTable.deleteWhere {
            (VoiceNoteTable.userId eq userId) and (VoiceNoteTable.id eq id)
        }
        rowsDeleted == 1
    }

    @OptIn(ExperimentalUuidApi::class)
    override suspend fun getVoiceNote(userId: Uuid, id: Uuid): VoiceNote? = withTransaction {
        VoiceNoteDAO.Companion
            .find { (VoiceNoteTable.userId eq userId) and (VoiceNoteTable.id eq id) }
            .limit(1)
            .map(::voiceNoteDaoToModel)
            .firstOrNull()
    }
}