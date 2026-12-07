package `in`.hridayan.ashell.ai.data.remote.openai

import android.content.Context

/**
 * User supplied endpoint + model for the generic provider.
 *
 * Deliberately has no baked-in default: nothing is preset, the user fills both fields once in
 * 云端模型 and the values persist. Blank means "not configured yet".
 */
object CustomLlmPrefs {
    private const val PREFS_NAME = "custom_llm_prefs"
    private const val KEY_BASE_URL = "base_url"
    private const val KEY_MODEL_ID = "model_id"

    private fun prefs(context: Context) =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun getBaseUrl(context: Context): String =
        prefs(context).getString(KEY_BASE_URL, null)?.trim().orEmpty()

    fun setBaseUrl(context: Context, url: String) {
        prefs(context).edit().putString(KEY_BASE_URL, url.trim()).apply()
    }

    fun getModelId(context: Context): String =
        prefs(context).getString(KEY_MODEL_ID, null)?.trim().orEmpty()

    fun setModelId(context: Context, model: String) {
        prefs(context).edit().putString(KEY_MODEL_ID, model.trim()).apply()
    }

    fun isConfigured(context: Context): Boolean =
        getBaseUrl(context).isNotBlank() && getModelId(context).isNotBlank()

    /** Empty when unset; `/chat/completions` is appended once, never twice. */
    fun getChatCompletionsUrl(context: Context): String {
        val base = getBaseUrl(context).trimEnd('/')
        if (base.isEmpty()) return ""
        return if (base.endsWith("/chat/completions")) base else "$base/chat/completions"
    }
}
