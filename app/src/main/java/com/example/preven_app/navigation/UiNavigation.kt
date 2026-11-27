package com.example.preven_app.navigation

import android.app.Activity
import android.content.Intent
import android.widget.TextView
import com.example.preven_app.R
import com.example.preven_app.ui.*

object UiNavigation {

    fun openWelcome(activity: Activity) {
        val intent = Intent(activity, WelcomeActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        activity.startActivity(intent)
    }

    fun openAuthOptions(activity: Activity) {
        activity.startActivity(Intent(activity, AuthOptionsActivity::class.java))
    }

    fun openLogin(activity: Activity) {
        activity.startActivity(Intent(activity, LoginActivity::class.java))
    }

    fun openRegister(activity: Activity) {
        activity.startActivity(Intent(activity, RegisterActivity::class.java))
    }

    fun openAnonymousMode(activity: Activity) {
        activity.startActivity(Intent(activity, AnonymousModeActivity::class.java))
    }

    fun openPasswordRecovery(activity: Activity) {
        activity.startActivity(Intent(activity, PasswordRecoveryActivity::class.java))
    }

    fun openHome(activity: Activity) {
        val intent = Intent(activity, HomeActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
        activity.startActivity(intent)
    }

    fun openEmergency(activity: Activity) {
        activity.startActivity(Intent(activity, EmergencyActivity::class.java))
    }

    fun openServicesSearch(activity: Activity) {
        activity.startActivity(Intent(activity, ServicesSearchActivity::class.java))
    }

    fun openResourcesTips(activity: Activity) {
        activity.startActivity(Intent(activity, ResourcesTipsActivity::class.java))
    }

    fun openRegisterTip(activity: Activity) {
        activity.startActivity(Intent(activity, RegisterTipActivity::class.java))
    }

    fun openTipPublishedSuccess(activity: Activity) {
        activity.startActivity(Intent(activity, TipPublishedSuccessActivity::class.java))
    }

    fun openAppointmentsSchedule(activity: Activity) {
        activity.startActivity(Intent(activity, AppointmentsScheduleActivity::class.java))
    }

    fun openChatsList(activity: Activity) {
        activity.startActivity(Intent(activity, ChatsListActivity::class.java))
    }

    fun openCreatePersonalChat(activity: Activity) {
        activity.startActivity(Intent(activity, CreatePersonalChatActivity::class.java))
    }

    fun openMeetingChat(activity: Activity) {
        activity.startActivity(Intent(activity, MeetingChatActivity::class.java))
    }

    fun openMeetingsMenu(activity: Activity) {
        activity.startActivity(Intent(activity, MeetingsMenuActivity::class.java))
    }

    fun openMeetingsManagement(activity: Activity) {
        activity.startActivity(Intent(activity, MeetingsManagementActivity::class.java))
    }

    fun openProfessionalLogin(activity: Activity) {
        activity.startActivity(Intent(activity, ProfessionalLoginActivity::class.java))
    }

    fun openProfessionalsManagement(activity: Activity) {
        activity.startActivity(Intent(activity, ProfessionalsManagementActivity::class.java))
    }

    fun openAdolescentRecord(activity: Activity) {
        activity.startActivity(Intent(activity, AdolescentRecordActivity::class.java))
    }

    fun openAdminUsers(activity: Activity) {
        activity.startActivity(Intent(activity, AdminUsersActivity::class.java))
    }

    fun openChatbot(activity: Activity) {
        activity.startActivity(Intent(activity, ChatbotActivity::class.java))
    }

    fun openUserProfile(activity: Activity) {
        activity.startActivity(Intent(activity, UserProfileActivity::class.java))
    }

    /**
     * Helper to wire navigation listeners for layout_bottom_nav.xml
     */
    fun setupBottomNav(
        activity: Activity,
        navInicio: TextView?,
        navEmergencia: TextView?,
        navChat: TextView?,
        navChatbot: TextView?,
        navRecursos: TextView?,
        navPerfil: TextView?
    ) {
        navInicio?.setOnClickListener { openHome(activity) }
        navEmergencia?.setOnClickListener { openEmergency(activity) }
        navChat?.setOnClickListener { openChatsList(activity) }
        navChatbot?.setOnClickListener { openChatbot(activity) }
        navRecursos?.setOnClickListener { openResourcesTips(activity) }
        navPerfil?.setOnClickListener { openUserProfile(activity) }
    }
}