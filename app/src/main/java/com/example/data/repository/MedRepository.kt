package com.example.data.repository

import com.example.data.database.BlogArticleDao
import com.example.data.database.ClinicalTrialDao
import com.example.data.model.BlogArticle
import com.example.data.model.ClinicalTrial
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull

class MedRepository(
    private val clinicalTrialDao: ClinicalTrialDao,
    private val blogArticleDao: BlogArticleDao
) {
    val allTrials: Flow<List<ClinicalTrial>> = clinicalTrialDao.getAllTrials()
    val allArticles: Flow<List<BlogArticle>> = blogArticleDao.getAllArticles()

    fun getTrialById(id: String): Flow<ClinicalTrial?> = clinicalTrialDao.getTrialById(id)
    fun getArticleById(id: String): Flow<BlogArticle?> = blogArticleDao.getArticleById(id)

    suspend fun updateBookmarkStatus(id: String, isBookmarked: Boolean) {
        clinicalTrialDao.updateBookmarkStatus(id, isBookmarked)
    }

    suspend fun populateInitialDataIfNeeded() {
        // If the database is empty, seed it with the required initial clinical trials and blog resources
        val existingTrials = allTrials.firstOrNull()
        if (existingTrials.isNullOrEmpty()) {
            val mockTrials = listOf(
                ClinicalTrial(
                    id = "trial_1",
                    title = "Evaluation of Novel Therapeutics for Advanced Heart Failure",
                    phase = "Phase 3",
                    description = "A randomized, double-blind study to evaluate the efficacy and safety of MHZ-204 in adult patients with chronic heart failure.",
                    eligibility = "Patients aged 18-75 with chronic heart failure, EF < 35%, NYHA Class II-IV.",
                    siteInfo = "New York Presbyterian Hospital (Main site) & 2 other affiliate sites.",
                    location = "New York, NY (3 sites)",
                    status = "RECRUITING"
                ),
                ClinicalTrial(
                    id = "trial_2",
                    title = "Immunotherapy Efficacy in Early Stage Type 1 Diabetes",
                    phase = "Phase 2",
                    description = "Investigating the potential of targeted auto-immune suppression to delay the progression of recent-onset Type 1 Diabetes.",
                    eligibility = "Individuals aged 12-45 diagnosed with T1D within the last 100 days with positive autoantibodies.",
                    siteInfo = "Joslin Diabetes Center, Boston, MA.",
                    location = "Boston, MA (1 site)",
                    status = "RECRUITING"
                ),
                ClinicalTrial(
                    id = "trial_3",
                    title = "Gene Therapy for Rare Pediatric Neurological Disorders",
                    phase = "Phase 1/2",
                    description = "First-in-human dose-escalation study assessing safety and tolerability of AAV-mediated gene transfer.",
                    eligibility = "Pediatric patients aged 1-10 with confirmed gene mutation causing specific motor neuron delays.",
                    siteInfo = "Ann & Robert H. Lurie Children's Hospital, Chicago, IL.",
                    location = "Multiple Locations",
                    status = "ACTIVE, NOT RECRUITING"
                ),
                ClinicalTrial(
                    id = "trial_4",
                    title = "Efficacy of Immunotherapy in Colorectal Cancer Metastases",
                    phase = "Phase 3",
                    description = "Open-label study to evaluate the effectiveness of combined checkpoint blockade in MSI-H metastatic colorectal cancer.",
                    eligibility = "Adult patients with Stage IV colorectal cancer showing mismatch repair deficiency (dMMR/MSI-H).",
                    siteInfo = "MD Anderson Cancer Center, Houston, TX.",
                    location = "Houston, TX (1 site)",
                    status = "RECRUITING"
                ),
                ClinicalTrial(
                    id = "trial_5",
                    title = "Beta-Amyloid Clearance in Early Alzheimers Disease",
                    phase = "Phase 2",
                    description = "Assessing cognitive preservation and plaque clearance in patients treated with the experimental monoclonal antibody MHZ-Alz5.",
                    eligibility = "Adults aged 50-85 with mild cognitive impairment (MCI) and positive amyloid PET scan.",
                    siteInfo = "UCSF Memory and Aging Center, San Francisco, CA.",
                    location = "San Francisco, CA (1 site)",
                    status = "RECRUITING"
                )
            )
            clinicalTrialDao.insertTrials(mockTrials)
        }

        val existingArticles = allArticles.firstOrNull()
        if (existingArticles.isNullOrEmpty()) {
            val mockArticles = listOf(
                BlogArticle(
                    id = "article_1",
                    title = "Transforming Clinical Research: Bridging Innovation, Access and Impact",
                    content = "The clinical trials industry is on the cusp of a revolutionary transformation. For decades, the process of bringing new therapeutics from bench to bedside has been characterized by immense costs, slow enrollment timelines, and a lack of participant diversity. Today, a new wave of technologies—ranging from machine learning to remote biosensors—is bridging these gaps, enhancing access, and bringing research directly to diverse patient populations.\n\nBy leveraging AI-powered matching algorithms, clinical research platforms like MedHealthZone are matching patients to highly specific trials in seconds, a process that used to take doctors months of manual searching. This increases clinical trial efficiency and gives patients with rare or advanced conditions access to life-saving treatments that they otherwise might never have discovered. The future of healthcare is collaborative, connected, and patient-centric.",
                    date = "Oct 24, 2023",
                    author = "Dr. Sarah Jenkins",
                    readingTime = "5 min read"
                ),
                BlogArticle(
                    id = "article_2",
                    title = "New Protocols for Remote Patient Monitoring",
                    content = "Wearable sensors and home-based clinical equipment are paving the way for decentralized trials. By enabling real-time physiological tracking (e.g., heart rate variability, glucose spikes, sleep metrics) directly from patients' homes, researchers can gather high-frequency data while dramatically reducing the burden of clinic visits on participants.\n\nThis article outlines the standard validation frameworks, security measures, and data privacy protocols essential for deploying remote monitoring technologies in Phase II and Phase III trials, ensuring both patient safety and data integrity.",
                    date = "Oct 22, 2023",
                    author = "Marcus Chen",
                    readingTime = "7 min read"
                ),
                BlogArticle(
                    id = "article_3",
                    title = "Phase III Results: Cardiovascular Modulators",
                    content = "Cardiology research has hit a major milestone with the publication of Phase III results for the next-generation sodium-glucose cotransporter inhibitors. In a randomized multi-center study involving over 5,000 patients, researchers reported a 28% reduction in cardiovascular mortality and heart failure hospitalizations.\n\nThis comprehensive brief covers the primary endpoint data, safety margin analysis, and key implications for clinicians prescribing cardiac regimens.",
                    date = "Oct 18, 2023",
                    author = "Editorial Team",
                    readingTime = "4 min read"
                ),
                BlogArticle(
                    id = "article_4",
                    title = "Genomic Sequencing Speeds Reach New Highs",
                    content = "High-throughput genetic sequencing is transforming rare disease diagnosis. In a study conducted across several leading children's hospitals, whole-genome sequencing was completed in under 18 hours per patient. This speed allows intensive care units to diagnose rare metabolic and neurological conditions instantly, leading to tailored, life-saving adjustments to treatment protocols on day one.\n\nWe review the technological architecture of these ultra-fast sequencers and how they are being integrated into standard clinical workflows.",
                    date = "Oct 15, 2023",
                    author = "Elena Rostova",
                    readingTime = "6 min read"
                )
            )
            blogArticleDao.insertArticles(mockArticles)
        }
    }
}
