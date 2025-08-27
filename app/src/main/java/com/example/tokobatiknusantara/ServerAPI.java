
package com.example.tokobatiknusantara;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ServerAPI {

    public static String BASE_URL_Image="http://192.168.101.224/API-Nusantara/img/";
    public static String BASE_URL="http://192.168.101.224/API-Nusantara/";

    private static Retrofit retrofit;

    public static Retrofit getClient() {
        if (retrofit == null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit;
    }

}
