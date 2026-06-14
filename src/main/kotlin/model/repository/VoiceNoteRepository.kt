package com.eternalfairy.model.repository

import com.eternalfairy.db.VoiceNoteDAO
import com.eternalfairy.db.VoiceNoteTable
import com.eternalfairy.db.voiceNoteDaoToModel
import com.eternalfairy.db.withTransaction
import com.eternalfairy.model.data.VoiceNote
import org.jetbrains.exposed.v1.core.eq
import org.jetbrains.exposed.v1.jdbc.deleteWhere
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

class VoiceNoteRepository: IVoiceNoteRepository {
    @OptIn(ExperimentalUuidApi::class)
    override suspend fun deleteVoiceNote(id: Uuid): Boolean = withTransaction{
        val rowsDeleted = VoiceNoteTable.deleteWhere {
            VoiceNoteTable.id eq id
        }
        rowsDeleted == 1
    }

    @OptIn(ExperimentalUuidApi::class)
    override suspend fun getVoiceNote(id: Uuid): VoiceNote? = withTransaction {
        VoiceNoteDAO
            .find { (VoiceNoteTable.id eq id) }
            .limit(1)
            .map(::voiceNoteDaoToModel)
            .firstOrNull()
    }

    @OptIn(ExperimentalUuidApi::class)
    override suspend fun insertVoiceNote(voiceNote: VoiceNote): Unit = withTransaction {
        VoiceNoteDAO.new {
//            id = voiceNote.id
//            createdAt = // TODO: insert timestamp with time zone
//            userId = // TODO: insert user id
            uri = voiceNote.uri
            duration = voiceNote.duration
            recordedAt = voiceNote.recordedAt
            activityId = voiceNote.activityId
        }
    }
}