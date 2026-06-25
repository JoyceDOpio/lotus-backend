package com.eternalfairy.db

import com.eternalfairy.domain.activity.Activity
import com.eternalfairy.domain.day.Day
import com.eternalfairy.domain.goal.Goal
import com.eternalfairy.domain.PostgresObject
import com.eternalfairy.domain.task.Task
import com.eternalfairy.domain.user.User
import com.eternalfairy.domain.userProfile.UserProfile
import com.eternalfairy.domain.voiceNote.VoiceNote
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.jetbrains.exposed.v1.core.Table
import org.jetbrains.exposed.v1.core.dao.id.EntityID
import org.jetbrains.exposed.v1.core.dao.id.IdTable
import org.jetbrains.exposed.v1.core.dao.id.IntIdTable
import org.jetbrains.exposed.v1.core.dao.id.UuidTable
import org.jetbrains.exposed.v1.core.dao.id.java.UUIDTable
import org.jetbrains.exposed.v1.dao.IntEntity
import org.jetbrains.exposed.v1.dao.IntEntityClass
import org.jetbrains.exposed.v1.dao.UuidEntity
import org.jetbrains.exposed.v1.dao.UuidEntityClass
import org.jetbrains.exposed.v1.dao.java.UUIDEntity
import org.jetbrains.exposed.v1.dao.java.UUIDEntityClass
import kotlin.uuid.ExperimentalUuidApi
import org.jetbrains.exposed.v1.datetime.*
import org.jetbrains.exposed.v1.jdbc.JdbcTransaction
import org.jetbrains.exposed.v1.jdbc.transactions.inTopLevelSuspendTransaction
import java.util.UUID
import kotlin.uuid.Uuid

object ActivityTable : UuidTable("activities") {
//    @OptIn(ExperimentalUuidApi::class)
//    val id = uuid("id").autoGenerate()
    val createdAt = timestamp("created_at").defaultExpression(CurrentTimestamp)
    @OptIn(ExperimentalUuidApi::class)
    val userId = uuid("id").references(UserProfileTable.id)
    val activityDate = date("activity_date")
    val startTime = time("start_time")
    val endTime = time("end_time").nullable()
    val title = varchar("title", 50)
    val note = text("note").nullable()
    @OptIn(ExperimentalUuidApi::class)
    val mainActivityId = uuid("main_activity_id").nullable()
}

class ActivityDAO @OptIn(ExperimentalUuidApi::class) constructor(id: EntityID<Uuid>) : UuidEntity(id) {
    companion object : UuidEntityClass<ActivityDAO>(ActivityTable)

//    @OptIn(ExperimentalUuidApi::class)
//    var id by ActivityTable.id
    @OptIn(ExperimentalUuidApi::class)
    var createdAt by ActivityTable.createdAt
    @OptIn(ExperimentalUuidApi::class)
    var userId by ActivityTable.userId
    @OptIn(ExperimentalUuidApi::class)
    var activityDate by ActivityTable.activityDate
    @OptIn(ExperimentalUuidApi::class)
    var startTime by ActivityTable.startTime
    @OptIn(ExperimentalUuidApi::class)
    var endTime by ActivityTable.endTime
    @OptIn(ExperimentalUuidApi::class)
    var title by ActivityTable.title
    @OptIn(ExperimentalUuidApi::class)
    var note by ActivityTable.note
    @OptIn(ExperimentalUuidApi::class)
    var mainActivityId by ActivityTable.mainActivityId
}

object DayTable : UuidTable("days") {
//    @OptIn(ExperimentalUuidApi::class)
//    val id = uuid("id").autoGenerate()
    val createdAt = timestamp("created_at").defaultExpression(CurrentTimestamp)
    @OptIn(ExperimentalUuidApi::class)
    val userId = uuid("id").references(UserProfileTable.id)
    val dayDate = date("day_date")
    val activeTimeStart = time("active_time_start")
    val activeTimeEnd = time("active_time_end")
    val actualActiveTimeStart = time("actual_active_time_start").nullable()
    val actualActiveTimeEnd = time("actual_active_time_end").nullable()
}

class DayDAO @OptIn(ExperimentalUuidApi::class) constructor(id: EntityID<Uuid>) : UuidEntity(id) {
    companion object : UuidEntityClass<DayDAO>(DayTable)

//    @OptIn(ExperimentalUuidApi::class)
//    var id by DayTable.id
@OptIn(ExperimentalUuidApi::class)
var createdAt by DayTable.createdAt
    @OptIn(ExperimentalUuidApi::class)
    var userId by DayTable.userId
    @OptIn(ExperimentalUuidApi::class)
    var dayDate by DayTable.dayDate
    @OptIn(ExperimentalUuidApi::class)
    var activeTimeStart by DayTable.activeTimeStart
    @OptIn(ExperimentalUuidApi::class)
    var activeTimeEnd by DayTable.activeTimeEnd
    @OptIn(ExperimentalUuidApi::class)
    var actualActiveTimeStart by DayTable.actualActiveTimeStart
    @OptIn(ExperimentalUuidApi::class)
    var actualActiveTimeEnd by DayTable.actualActiveTimeEnd
}

object GoalTable : UuidTable("goals") {
//    @OptIn(ExperimentalUuidApi::class)
//    val id = uuid("id").autoGenerate()
    val createdAt = timestamp("created_at").defaultExpression(CurrentTimestamp)
    @OptIn(ExperimentalUuidApi::class)
    val userId = uuid("id").references(UserProfileTable.id)
    val title = varchar("title", 50)
    val priority = integer("priority").nullable()
}

class GoalDAO @OptIn(ExperimentalUuidApi::class) constructor(id: EntityID<Uuid>) : UuidEntity(id) {
    companion object : UuidEntityClass<GoalDAO>(GoalTable)

//    @OptIn(ExperimentalUuidApi::class)
//    var id by GoalTable.id
@OptIn(ExperimentalUuidApi::class)
var createdAt by GoalTable.createdAt
    @OptIn(ExperimentalUuidApi::class)
    var userId by GoalTable.userId
    @OptIn(ExperimentalUuidApi::class)
    var title by GoalTable.title
    @OptIn(ExperimentalUuidApi::class)
    var priority by GoalTable.priority
}

object TaskTable : UuidTable("tasks") {
//    @OptIn(ExperimentalUuidApi::class)
//    val id = uuid("id").autoGenerate()
    val createdAt = timestamp("created_at").defaultExpression(CurrentTimestamp)
    @OptIn(ExperimentalUuidApi::class)
    val userId = uuid("id").references(UserProfileTable.id)
    val taskDate = date("task_date").nullable()
    val startTime = time("start_time").nullable()
    val endTime = time("end_time").nullable()
    val title = varchar("title", 50)
    val description = text("description").nullable()
    val priority = integer("priority").nullable()
    val pinned = bool("pinned")
}

class TaskDAO @OptIn(ExperimentalUuidApi::class) constructor(id: EntityID<Uuid>) : UuidEntity(id) {
    companion object : UuidEntityClass<TaskDAO>(TaskTable)

//    @OptIn(ExperimentalUuidApi::class)
//    var id by TaskTable.id
    @OptIn(ExperimentalUuidApi::class)
    var createdAt by TaskTable.createdAt
    @OptIn(ExperimentalUuidApi::class)
    var userId by TaskTable.userId
    @OptIn(ExperimentalUuidApi::class)
    var taskDate by TaskTable.taskDate
    @OptIn(ExperimentalUuidApi::class)
    var startTime by TaskTable.startTime
    @OptIn(ExperimentalUuidApi::class)
    var endTime by TaskTable.endTime
    @OptIn(ExperimentalUuidApi::class)
    var title by TaskTable.title
    @OptIn(ExperimentalUuidApi::class)
    var description by TaskTable.description
    @OptIn(ExperimentalUuidApi::class)
    var priority by TaskTable.priority
    @OptIn(ExperimentalUuidApi::class)
    var pinned by TaskTable.pinned
}

object UserTable : UuidTable("users") {
    //    @OptIn(ExperimentalUuidApi::class)
//    val id = uuid("id").autoGenerate()
    val createdAt = timestamp("created_at").defaultExpression(CurrentTimestamp)
    //    val firstName = varchar("first_name", 100)
//    val lastName = varchar("last_name", 100)
//    val name = varchar("first_name", 100)
    val email = varchar("email", 100)
    val password = text("password").uniqueIndex()
    val salt = text("salt").uniqueIndex()
//    val cognitoSub = text("cognito_sub").uniqueIndex()
}

class UserDAO @OptIn(ExperimentalUuidApi::class) constructor(id: EntityID<Uuid>) : UuidEntity(id) {
    companion object : UuidEntityClass<UserDAO>(UserTable)

//    @OptIn(ExperimentalUuidApi::class)
//    var id by UserTable.id
    @OptIn(ExperimentalUuidApi::class)
    var createdAt by UserTable.createdAt
    @OptIn(ExperimentalUuidApi::class)
    var email by UserTable.email
    @OptIn(ExperimentalUuidApi::class)
    var password by UserTable.password
    @OptIn(ExperimentalUuidApi::class)
    var salt by UserTable.salt
//    var cognitoSub by UserTable.cognitoSub
}

object UserProfileTable : UuidTable("user_profiles") {
//    @OptIn(ExperimentalUuidApi::class)
//    val id = uuid("id").autoGenerate()
    val createdAt = timestamp("created_at").defaultExpression(CurrentTimestamp)
    //    val firstName = varchar("first_name", 100)
//    val lastName = varchar("last_name", 100)
    val name = varchar("name", 100)
//    val email = varchar("email", 100)
//    val cognitoSub = text("cognito_sub").uniqueIndex()
}

class UserProfileDAO @OptIn(ExperimentalUuidApi::class) constructor(id: EntityID<Uuid>) : UuidEntity(id) {
    companion object : UuidEntityClass<UserProfileDAO>(UserProfileTable)

//    @OptIn(ExperimentalUuidApi::class)
//    var id by UserProfileTable.id
    @OptIn(ExperimentalUuidApi::class)
    var createdAt by UserProfileTable.createdAt
//    @OptIn(ExperimentalUuidApi::class)
//    var firstName by UserProfileTable.firstName
//    @OptIn(ExperimentalUuidApi::class)
//    var lastName by UserProfileTable.lastName
    @OptIn(ExperimentalUuidApi::class)
    var name by UserProfileTable.name
//    @OptIn(ExperimentalUuidApi::class)
//    var email by UserProfileTable.email
//    @OptIn(ExperimentalUuidApi::class)
//    var cognitoSub by UserProfileTable.cognitoSub
}

object VoiceNoteTable : UuidTable("voice_notes") {
//    @OptIn(ExperimentalUuidApi::class)
//    val id = uuid("id").autoGenerate()
    val createdAt = timestamp("created_at").defaultExpression(CurrentTimestamp)
    @OptIn(ExperimentalUuidApi::class)
    val userId = uuid("id").references(UserProfileTable.id)
    val uri = varchar("uri", 50)
    val duration = long("duration")
    val recordedAt = timestamp("recorded_at")
    @OptIn(ExperimentalUuidApi::class)
    val activityId = uuid("activity_id")
}

class VoiceNoteDAO @OptIn(ExperimentalUuidApi::class) constructor(id: EntityID<Uuid>) : UuidEntity(id) {
    companion object : UuidEntityClass<VoiceNoteDAO>(VoiceNoteTable)

//    @OptIn(ExperimentalUuidApi::class)
//    var id by VoiceNoteTable.id
    @OptIn(ExperimentalUuidApi::class)
    var createdAt by VoiceNoteTable.createdAt
    @OptIn(ExperimentalUuidApi::class)
    var userId by VoiceNoteTable.userId
    @OptIn(ExperimentalUuidApi::class)
    var uri by VoiceNoteTable.uri
    @OptIn(ExperimentalUuidApi::class)
    var duration by VoiceNoteTable.duration
    @OptIn(ExperimentalUuidApi::class)
    var recordedAt by VoiceNoteTable.recordedAt
    @OptIn(ExperimentalUuidApi::class)
    var activityId by VoiceNoteTable.activityId
}

suspend fun <T> withTransaction(block: suspend JdbcTransaction.() -> T): T = withContext(Dispatchers.IO) {
    inTopLevelSuspendTransaction { block() }
}

@OptIn(ExperimentalUuidApi::class)
fun activityDaoToModel(dao: ActivityDAO) = Activity(
    id = dao.id.value,
    date = dao.activityDate,
    startTime = dao.startTime,
    endTime = dao.endTime,
    title = dao.title,
    note = dao.note,
    mainActivityId = dao.mainActivityId
)

@OptIn(ExperimentalUuidApi::class)
fun dayDaoToModel(dao: DayDAO) = Day(
    id = dao.id.value,
    date = dao.dayDate,
    activeTimeStart = dao.activeTimeStart,
    activeTimeEnd = dao.activeTimeEnd,
    actualActiveTimeStart = dao.actualActiveTimeStart,
    actualActiveTimeEnd = dao.actualActiveTimeEnd
)

@OptIn(ExperimentalUuidApi::class)
fun goalDaoToModel(dao: GoalDAO) = Goal(
    id = dao.id.value,
    title = dao.title,
    priority = dao.priority
)

@OptIn(ExperimentalUuidApi::class)
fun taskDaoToModel(dao: TaskDAO) = Task(
    id = dao.id.value,
    date = dao.taskDate,
    startTime = dao.startTime,
    endTime = dao.endTime,
    title = dao.title,
    description = dao.description,
    priority = dao.priority,
    pinned = dao.pinned
)

//@OptIn(ExperimentalUuidApi::class)
//fun userProfileDaoToModel(dao: UserProfileDAO) = UserProfile(
//    id = dao.id.value,
////    firstName = dao.firstName,
////    lastName = dao.lastName,
//    name = dao.name,
//    email = dao.email,
//    cognitoSub = dao.cognitoSub
//)

@OptIn(ExperimentalUuidApi::class)
fun userDaoToModel(dao: UserDAO) = PostgresObject(
    id = dao.id.value,
    data = User(
        email = dao.email,
        password = dao.password,
        salt = dao.salt
    )
)

@OptIn(ExperimentalUuidApi::class)
fun userProfileDaoToModel(dao: UserProfileDAO) = UserProfile(
    id = dao.id.value,
    name = dao.name
)

@OptIn(ExperimentalUuidApi::class)
fun voiceNoteDaoToModel(dao: VoiceNoteDAO) = VoiceNote(
    id = dao.id.value,
    uri = dao.uri,
    duration = dao.duration,
    recordedAt = dao.recordedAt,
    activityId = dao.activityId
)