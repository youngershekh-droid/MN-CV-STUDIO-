package com.mncvstudio.app.ui.navigation

object AppRoutes {
    const val SPLASH = "splash"
    const val HOME = "home"
    const val EDITOR = "editor/{cvId}"
    const val TEMPLATES = "templates/{cvId}"
    const val PREVIEW = "preview/{cvId}"
    const val COVER_LETTER = "cover_letter/{cvId}"
    const val SETTINGS = "settings"

    fun editor(cvId: String) = "editor/$cvId"
    fun templates(cvId: String) = "templates/$cvId"
    fun preview(cvId: String) = "preview/$cvId"
    fun coverLetter(cvId: String) = "cover_letter/$cvId"
}
