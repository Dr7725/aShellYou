package `in`.hridayan.ashell.ai.data.remote.catalog

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import `in`.hridayan.ashell.ai.data.remote.openai.CustomLlmPrefs
import `in`.hridayan.ashell.core.common.domain.model.ai.ModelTier
import `in`.hridayan.ashell.core.common.domain.provider.LlmModelCatalog
import `in`.hridayan.ashell.core.common.domain.provider.LlmProvider
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Serves each provider's fallback chain from its live catalog, local cache, or static seed floor.
 */
@Singleton
class LlmModelCatalogImpl @Inject constructor(
    private val geminiModelCatalog: GeminiModelCatalog,
    private val groqModelCatalog: GroqModelCatalog,
    private val openRouterModelCatalog: OpenRouterModelCatalog,
    @ApplicationContext private val context: Context,
) : LlmModelCatalog {

    override suspend fun chain(
        provider: LlmProvider,
        tier: ModelTier,
        toolsRequired: Boolean,
        preferReasoning: Boolean,
    ): List<String> = when (provider) {
        LlmProvider.Gemini -> geminiModelCatalog.chain(tier, toolsRequired, preferReasoning)
        LlmProvider.Groq -> groqModelCatalog.chain(tier, toolsRequired, preferReasoning)
        LlmProvider.OpenRouter -> openRouterModelCatalog.chain(tier, toolsRequired, preferReasoning)
        LlmProvider.Custom -> listOfNotNull(CustomLlmPrefs.getModelId(context).takeIf { it.isNotBlank() })
    }
}
