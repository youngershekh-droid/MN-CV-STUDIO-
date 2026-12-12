package com.mncvstudio.app.domain.model

import java.util.UUID

enum class CvTemplateType(
    val displayName: String,
    val description: String
) {
    MODERN_PROFESSIONAL("Modern Professional", "Clean two-tone header with structured sections"),
    CLASSIC_CORPORATE("Classic Corporate", "Traditional formal layout for corporate roles"),
    MINIMALIST("Minimalist", "High-whitespace editorial design"),
    EXECUTIVE("Executive", "Leadership-focused layout with strong visual hierarchy"),
    CREATIVE("Creative", "Sidebar accent layout for design & media roles"),
    INTERNATIONAL("International", "Global standard layout supporting photo & nationality"),
    ATS_FRIENDLY("ATS-Friendly", "Single-column parser-safe layout for online portals"),
    FRESH_GRADUATE("Fresh Graduate", "Highlights education, projects & skills first")
}

enum class LanguageProficiency(val label: String) {
    NATIVE("Native / Bilingual"),
    FLUENT("Fluent (C1–C2)"),
    PROFESSIONAL("Professional Working (B2)"),
    INTERMEDIATE("Intermediate (B1)"),
    BASIC("Basic (A1–A2)")
}

enum class AdditionalSectionType(val defaultTitle: String) {
    CERTIFICATIONS("Certifications"),
    PROJECTS("Projects"),
    AWARDS("Awards & Honors"),
    REFERENCES("References"),
    VOLUNTEER("Volunteer Experience"),
    ACHIEVEMENTS("Professional Achievements")
}

data class PersonalInfo(
    val fullName: String = "",
    val professionalTitle: String = "",
    val profilePhotoUri: String? = null,
    val email: String = "",
    val phone: String = "",
    val address: String = "",
    val country: String = "",
    val nationality: String = "",
    val professionalSummary: String = "",
    val careerObjective: String = ""
)

data class EducationEntry(
    val id: String = UUID.randomUUID().toString(),
    val institutionName: String = "",
    val degree: String = "",
    val subject: String = "",
    val startDate: String = "",
    val graduationDate: String = "",
    val gradeOrGpa: String = ""
)

data class WorkExperienceEntry(
    val id: String = UUID.randomUUID().toString(),
    val companyName: String = "",
    val jobTitle: String = "",
    val location: String = "",
    val startDate: String = "",
    val endDate: String = "",
    val isCurrentRole: Boolean = false,
    val responsibilities: String = "",
    val achievements: String = ""
)

data class LanguageEntry(
    val id: String = UUID.randomUUID().toString(),
    val name: String = "",
    val proficiency: LanguageProficiency = LanguageProficiency.PROFESSIONAL
)

data class AdditionalSectionItem(
    val id: String = UUID.randomUUID().toString(),
    val title: String = "",
    val subtitle: String = "",
    val date: String = "",
    val description: String = ""
)

data class AdditionalSection(
    val id: String = UUID.randomUUID().toString(),
    val type: AdditionalSectionType,
    val customTitle: String = type.defaultTitle,
    val items: List<AdditionalSectionItem> = emptyList()
)

data class CoverLetter(
    val recipientName: String = "",
    val recipientTitle: String = "",
    val companyName: String = "",
    val companyAddress: String = "",
    val subject: String = "",
    val body: String = "",
    val date: String = ""
)

data class CvProfile(
    val id: String = UUID.randomUUID().toString(),
    val title: String = "My CV",
    val languageCode: String = "en",
    val template: CvTemplateType = CvTemplateType.MODERN_PROFESSIONAL,
    val personalInfo: PersonalInfo = PersonalInfo(),
    val educationList: List<EducationEntry> = emptyList(),
    val experienceList: List<WorkExperienceEntry> = emptyList(),
    val technicalSkills: List<String> = emptyList(),
    val softSkills: List<String> = emptyList(),
    val languages: List<LanguageEntry> = emptyList(),
    val additionalSections: List<AdditionalSection> = emptyList(),
    val coverLetter: CoverLetter = CoverLetter(),
    val updatedAtMillis: Long = System.currentTimeMillis()
)
