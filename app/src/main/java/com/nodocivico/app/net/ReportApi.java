package com.nodocivico.app.net;

import com.nodocivico.app.data.Report;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.*;

public interface ReportApi {
    @GET("reports") Call<List<RemoteReport>> list();
    @POST("reports") Call<RemoteReport> create(@Body RemoteReport r);
    @PUT("reports/{id}") Call<RemoteReport> update(@Path("id") String id, @Body RemoteReport r);
    @GET("categories") Call<List<String>> categories();
}
