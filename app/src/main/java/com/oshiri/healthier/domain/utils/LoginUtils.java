package com.oshiri.healthier.domain.utils;

import android.content.Context;
import android.content.SharedPreferences;

import androidx.annotation.NonNull;
import androidx.security.crypto.EncryptedSharedPreferences;
import androidx.security.crypto.MasterKey;

import com.oshiri.healthier.domain.vo.UserVO;

import java.io.IOException;
import java.security.GeneralSecurityException;

public class LoginUtils {

    public static final String KEY_LOGGED = "isLogged";
    public static final String KEY_USERNAME = "username";
    private static final String KEY_EMAIL = "email";

    public static void setSharedPreferences(Context context, UserVO user) {
        SharedPreferences sharedPreferences = getSharedPreferences(context);

        SharedPreferences.Editor edit = sharedPreferences.edit();

        edit.putBoolean(KEY_LOGGED, true);
        edit.putString(KEY_USERNAME, user.getName() + user.getSurname());
        edit.putString(KEY_EMAIL, user.getEmail());

        edit.apply();
    }

    @NonNull
    public static SharedPreferences getSharedPreferences(Context context)  {

        try {
            MasterKey mainKey = new MasterKey.Builder(context)
                    .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
                    .build();

            return EncryptedSharedPreferences
                    .create(
                            context.getApplicationContext(),
                            "keys",
                            mainKey,
                            EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
                            EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
                    );
        } catch (GeneralSecurityException | IOException e) {
            throw new RuntimeException(e);
        }
    }

}
