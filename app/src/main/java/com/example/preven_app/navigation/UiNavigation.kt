package com.example.preven_app.navigation

import android.app.Activity
import android.content.Intent
import android.graphics.Typeface
import android.view.View
import android.widget.TextView
import androidx.core.content.ContextCompat
import com.example.preven_app.R
import com.example.preven_app.ui.*

object UiNavigation {

    enum class NavTab {
        HOME, SERVICES, RESOURCES, PROFILE, EMERGENCY, CHAT, CHATBOT, NONE
    }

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
        if (activity is HomeActivity) return
        val intent = Intent(activity, HomeActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
        activity.startActivity(intent)
    }

    fun openServicesSearch(activity: Activity) {
        if (activity is ServicesSearchActivity) return
        val intent = Intent(activity, ServicesSearchActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
        activity.startActivity(intent)
    }

    fun openResourcesTips(activity: Activity) {
        if (activity is ResourcesTipsActivity) return
        val intent = Intent(activity, ResourcesTipsActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
        activity.startActivity(intent)
    }

    fun openUserProfile(activity: Activity) {
        if (activity is UserProfileActivity) return
        val intent = Intent(activity, UserProfileActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
        activity.startActivity(intent)
    }

    fun openEmergency(activity: Activity) {
        if (activity is EmergencyActivity) return
        val intent = Intent(activity, EmergencyActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
        activity.startActivity(intent)
    }

    fun openChatsList(activity: Activity) {
        if (activity is ChatsListActivity) return
        val intent = Intent(activity, ChatsListActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
        activity.startActivity(intent)
    }

    fun openChatbot(activity: Activity) {
        if (activity is ChatbotActivity) return
        val intent = Intent(activity, ChatbotActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
        activity.startActivity(intent)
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

    /**
     * Overload for legacy signature to prevent compilation errors.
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

    private fun findTextView(parent: View, vararg idNames: String): TextView? {
        val context = parent.context
        for (name in idNames) {
            val resId = context.resources.getIdentifier(name, "id", context.packageName)
            if (resId != 0) {
                val found = parent.findViewById<TextView>(resId)
                if (found != null) return found
            }
        }
        return null
    }

    /**
     * Connects bottom navigation clicks and highlights the active tab.
     * Searches dynamically for IDs in activity_home (navItemHome, navItemServices, etc.)
     * and in layout_bottom_nav (navInicio, navServicios, navRecursos, navPerfil, etc.).
     */
    fun setupBottomNav(activity: Activity, navContainerView: View, activeTab: NavTab = NavTab.NONE) {
        val vHome = findTextView(navContainerView, "navItemHome", "navInicio")
        val vServices = findTextView(navContainerView, "navItemServices", "navServicios")
        val vResources = findTextView(navContainerView, "navItemResources", "navRecursos")
        val vProfile = findTextView(navContainerView, "navItemProfile", "navPerfil")
        val vEmergency = findTextView(navContainerView, "navEmergencia")
        val vChat = findTextView(navContainerView, "navChat")
        val vChatbot = findTextView(navContainerView, "navChatbot")

        vHome?.setOnClickListener { openHome(activity) }
        vServices?.setOnClickListener { openServicesSearch(activity) }
        vResources?.setOnClickListener { openResourcesTips(activity) }
        vProfile?.setOnClickListener { openUserProfile(activity) }
        vEmergency?.setOnClickListener { openEmergency(activity) }
        vChat?.setOnClickListener { openChatsList(activity) }
        vChatbot?.setOnClickListener { openChatbot(activity) }

        val colorActive = ContextCompat.getColor(activity, R.color.primary)
        val colorInactive = ContextCompat.getColor(activity, R.color.text_secondary)
        val colorEmergency = ContextCompat.getColor(activity, R.color.emergency_red)

        fun highlight(tv: TextView?, isActive: Boolean, activeColor: Int = colorActive) {
            tv?.let {
                it.setTextColor(if (isActive) activeColor else colorInactive)
                it.setTypeface(null, if (isActive) Typeface.BOLD else Typeface.NORMAL)
            }
        }

        highlight(vHome, activeTab == NavTab.HOME)
        highlight(vServices, activeTab == NavTab.SERVICES)
        highlight(vResources, activeTab == NavTab.RESOURCES)
        highlight(vProfile, activeTab == NavTab.PROFILE)
        highlight(vChat, activeTab == NavTab.CHAT)
        highlight(vChatbot, activeTab == NavTab.CHATBOT)
        highlight(vEmergency, activeTab == NavTab.EMERGENCY, colorEmergency)
    }
}
