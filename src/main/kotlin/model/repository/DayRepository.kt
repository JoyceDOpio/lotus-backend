package com.eternalfairy.model.repository

import com.eternalfairy.db.ActivityTable
import com.eternalfairy.db.ActivityTable.activityDate
import com.eternalfairy.db.ActivityTable.endTime
import com.eternalfairy.db.ActivityTable.mainActivityId
import com.eternalfairy.db.ActivityTable.note
import com.eternalfairy.db.ActivityTable.startTime
import com.eternalfairy.db.ActivityTable.title
import com.eternalfairy.db.DayDAO
import com.eternalfairy.db.DayTable
import com.eternalfairy.db.dayDaoToModel
import com.eternalfairy.db.withTransaction
import com.eternalfairy.model.data.Day
import kotlinx.datetime.LocalDate
import org.jetbrains.exposed.v1.core.eq
import org.jetbrains.exposed.v1.jdbc.deleteWhere
import org.jetbrains.exposed.v1.r2dbc.update
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

class DayRepository: IDayRepository {
    @OptIn(ExperimentalUuidApi::class)
    override suspend fun deleteDay(id: Uuid): Boolean = withTransaction{
        val rowsDeleted = DayTable.deleteWhere {
            DayTable.id eq id
        }
        rowsDeleted == 1
    }

    override suspend fun getDay(date: LocalDate): Day? = withTransaction {
        DayDAO
            .find { (DayTable.dayDate eq date) }
            .limit(1)
            .map(::dayDaoToModel)
            .firstOrNull()
    }

    override suspend fun insertDay(day: Day): Unit = withTransaction {
        DayDAO.new {
//            id = day.id
//            createdAt = // TODO: insert timestamp with time zone
//            userId = // TODO: insert user id
            dayDate = day.date
            activeTimeStart = day.activeTimeStart
            activeTimeEnd = day.activeTimeEnd
            actualActiveTimeStart = day.actualActiveTimeStart
            actualActiveTimeEnd = day.actualActiveTimeEnd
        }
    }

    @OptIn(ExperimentalUuidApi::class)
    override suspend fun updateDay(day: Day) = withTransaction{
        DayTable.update({ DayTable.id eq day.id }) {
            it[dayDate] = day.date
            it[activeTimeStart] = day.activeTimeStart
            it[activeTimeEnd] = day.activeTimeEnd
            it[activeTimeEnd] = day.activeTimeEnd
            it[actualActiveTimeEnd] = day.actualActiveTimeEnd
        }
    }
}