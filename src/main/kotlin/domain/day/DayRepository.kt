package domain.day

import db.DayDAO
import db.DayTable
import db.dayDaoToModel
import db.withTransaction
import kotlinx.datetime.LocalDate
import org.jetbrains.exposed.v1.core.and
import org.jetbrains.exposed.v1.core.eq
import org.jetbrains.exposed.v1.jdbc.deleteWhere
import org.jetbrains.exposed.v1.r2dbc.update
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

class DayRepository: IDayRepository {
    @OptIn(ExperimentalUuidApi::class)
    override suspend fun addDay(userIdValue: Uuid, day: Day): Unit = withTransaction {
        DayDAO.new(day.id) {
            userId = userIdValue
            dayDate = day.date
            activeTimeStart = day.activeTimeStart
            activeTimeEnd = day.activeTimeEnd
            actualActiveTimeStart = day.actualActiveTimeStart
            actualActiveTimeEnd = day.actualActiveTimeEnd
        }
    }

    @OptIn(ExperimentalUuidApi::class)
    override suspend fun deleteDay(userId: Uuid, id: Uuid): Boolean = withTransaction {
        val rowsDeleted = DayTable.deleteWhere {
            (DayTable.userId eq userId) and (DayTable.id eq id)
        }
        rowsDeleted == 1
    }

    @OptIn(ExperimentalUuidApi::class)
    override suspend fun editDay(userId: Uuid, day: Day) = withTransaction {
        DayTable.update({ (DayTable.userId eq userId) and (DayTable.id eq day.id) }) {
            it[dayDate] = day.date
            it[activeTimeStart] = day.activeTimeStart
            it[activeTimeEnd] = day.activeTimeEnd
            it[activeTimeEnd] = day.activeTimeEnd
            it[actualActiveTimeEnd] = day.actualActiveTimeEnd
        }
    }

    @OptIn(ExperimentalUuidApi::class)
    override suspend fun getDay(userId: Uuid, date: LocalDate): Day? = withTransaction {
        DayDAO.Companion
            .find { (DayTable.userId eq userId) and (DayTable.dayDate eq date) }
            .limit(1)
            .map(::dayDaoToModel)
            .firstOrNull()
    }
}