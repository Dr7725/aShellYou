package `in`.hridayan.ashell.ai.data.remote.openai

import android.content.Context

object CustomLlmPrefs {
    private const val PREFS_NAME = "custom_llm_prefs"
    private const val KEY_BASE_URL = "base_url"
    private const val KEY_MODEL_ID = "model_id"

    const val DEFAULT_BASE_URL = "https://api.tokenhub.tencentcloudapi.com/v1"
    const val DEFAULT_MODEL_ID = "kimi-k3.1-pro"

    fun getBaseUrl(context: Context): String {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getString(KEY_BASE_URL, DEFAULT_BASE_URL)?.trim().takeIf { !it.isNullOrBlank() }
            ?: DEFAULT_BASE_URL
    }

    fun setBaseUrl(context: Context, url: String) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit().putString(KEY_BASE_URL, url.trim()).apply()
    }

    fun getModelId(context: Context): String {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getString(KEY_MODEL_ID, DEFAULT_MODEL_ID)?.trim().takeIf { !it.isNullOrBlank() }
            ?: DEFAULT_MODEL_ID
    }

    fun setModelId(context: Context, model: String) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit().putString(KEY_MODEL_ID, model.trim()).apply()
    }

    fun getChatCompletionsUrl(context: Context): String {
        val base = getBaseUrl(context).trimEnd('/')
        return if (base.endsWith("/chat/completions")) base else "$base/chat/completions"
    }
}
