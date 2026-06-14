package com.eternalfairy

import com.eternalfairy.model.repository.ActivityRepository
import com.eternalfairy.model.repository.DayRepository
import com.eternalfairy.model.repository.GoalRepository
import com.eternalfairy.model.repository.IActivityRepository
import com.eternalfairy.model.repository.IDayRepository
import com.eternalfairy.model.repository.IGoalRepository
import com.eternalfairy.model.repository.ITaskRepository
import com.eternalfairy.model.repository.IUserProfileRepository
import com.eternalfairy.model.repository.IVoiceNoteRepository
import com.eternalfairy.model.repository.TaskRepository
import com.eternalfairy.model.repository.UserProfileRepository
import com.eternalfairy.model.repository.VoiceNoteRepository
import io.ktor.server.engine.*
import io.ktor.server.application.*
import io.ktor.server.plugins.di.dependencies

fun main(args: Array<String>) {
    io.ktor.server.netty.EngineMain.main(args)
}

fun Application.configureDependencies() {
    dependencies {
        provide<IActivityRepository> {
            ActivityRepository()
        }
        provide<IDayRepository> {
            DayRepository()
        }
        provide<IGoalRepository> {
            GoalRepository()
        }
        provide<ITaskRepository> {
            TaskRepository()
        }
        provide<IUserProfileRepository> {
            UserProfileRepository()
        }
        provide<IVoiceNoteRepository> {
            VoiceNoteRepository()
        }
    }
}
