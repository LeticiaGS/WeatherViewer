package deitel.com.weatherviewer;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.inputmethod.InputMethodManager;
import android.view.View;
import android.widget.EditText;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

/**
 * MainActivity - Atividade principal do app WeatherViewer
 * Permite buscar previsão do tempo para uma cidade específica
 * Adaptado para consumir a API Agent Weather do professor Eduardo
 *
 * @author Leticia Gomes dos Santos
 * @discipline Programação III
 * @institution UEMG - Unidade Passos
 */
public class MainActivity extends AppCompatActivity {

    private static final String API_KEY = "AgentWeather2024_a8f3b9c1d7e2f5g6h4i9j0k1l2m3n4o5p6";
    private static final String BASE_URL =
            "http://agent-weathermap-env-env.eba-6pzgqekp.us-east-2.elasticbeanstalk.com/api/weather";
    private static final int DEFAULT_DAYS = 7;

    private List<Weather> weatherList = new ArrayList<>();
    private WeatherArrayAdapter weatherArrayAdapter;
    private ListView weatherListView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        weatherListView = findViewById(R.id.weatherListView);
        weatherArrayAdapter = new WeatherArrayAdapter(this, weatherList);
        weatherListView.setAdapter(weatherArrayAdapter);

        findViewById(R.id.fab).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                EditText locationEditText = findViewById(R.id.locationEditText);

                if (locationEditText.getText().toString().trim().isEmpty()) {
                    Snackbar.make(view, R.string.invalid_city, Snackbar.LENGTH_LONG).show();
                } else {
                    dismissKeyboard(locationEditText);
                    URL url = createURL(locationEditText.getText().toString());

                    if (url != null) {
                        GetWeatherTask getWeatherTask = new GetWeatherTask();
                        getWeatherTask.execute(url);
                    } else {
                        Snackbar.make(view, R.string.invalid_url, Snackbar.LENGTH_LONG).show();
                    }
                }
            }
        });
    }

    private void dismissKeyboard(View view) {
        InputMethodManager imm = (InputMethodManager)
                getSystemService(Context.INPUT_METHOD_SERVICE);
        imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    private URL createURL(String city) {
        try {
            String urlString = BASE_URL +
                    "?city=" + URLEncoder.encode(city.trim(), "UTF-8") +
                    "&days=" + DEFAULT_DAYS +
                    "&APPID=" + API_KEY;

            return new URL(urlString);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    private class GetWeatherTask extends AsyncTask<URL, Void, JSONObject> {

        @Override
        protected JSONObject doInBackground(URL... params) {
            HttpURLConnection connection = null;

            try {
                connection = (HttpURLConnection) params[0].openConnection();
                int response = connection.getResponseCode();

                if (response == HttpURLConnection.HTTP_OK) {
                    StringBuilder builder = new StringBuilder();

                    try (BufferedReader reader = new BufferedReader(
                            new InputStreamReader(connection.getInputStream()))) {

                        String line;
                        while ((line = reader.readLine()) != null) {
                            builder.append(line);
                        }
                    } catch (IOException e) {
                        e.printStackTrace();
                    }

                    return new JSONObject(builder.toString());
                }
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                if (connection != null) {
                    connection.disconnect();
                }
            }

            return null;
        }

        @Override
        protected void onPostExecute(JSONObject forecast) {
            convertJSONtoArrayList(forecast);
            weatherArrayAdapter.notifyDataSetChanged();
            weatherListView.smoothScrollToPosition(0);
        }
    }

    private void convertJSONtoArrayList(JSONObject forecast) {
        weatherList.clear();

        try {
            JSONArray daysArray = forecast.getJSONArray("days");

            for (int i = 0; i < daysArray.length(); ++i) {
                JSONObject day = daysArray.getJSONObject(i);

                // Extrai dados da API
                String dateString = day.getString("date");          // "2025-11-26"
                double minTempC = day.getDouble("minTempC");        // 20.5
                double maxTempC = day.getDouble("maxTempC");        // 28.9
                double humidityDecimal = day.getDouble("humidity"); // 0.75
                String description = day.getString("description");
                String iconEmoji = day.getString("icon");           // "⛅"

                // CONVERSÕES para o formato esperado pela classe Weather original:

                // 1. Converte data String para timestamp (milliseconds)
                long timestamp = convertDateToTimestamp(dateString);

                // 2. MANTÉM temperaturas em Celsius (não converte para Fahrenheit)
                double minTempC_final = minTempC;
                double maxTempC_final = maxTempC;

                // 3. Converte umidade decimal (0.75) para percentual (75.0)
                double humidityPercent = humidityDecimal * 100.0;

                // 4. Usa "01d" como código padrão já que não temos URL
                String iconCode = "01d";

                // Cria objeto Weather no formato original do livro
                weatherList.add(new Weather(
                        timestamp,
                        minTempC_final,
                        maxTempC_final,
                        humidityPercent,
                        description,
                        iconCode
                ));
            }

        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    /**
     * Converte data no formato "yyyy-MM-dd" para timestamp Unix (segundos)
     * Usa Locale pt_BR para dias da semana em português
     */
    private long convertDateToTimestamp(String dateString) {
        try {
            java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd",
                    new java.util.Locale("pt", "BR"));
            java.util.Date date = sdf.parse(dateString);
            if (date != null) {
                return date.getTime() / 1000;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return System.currentTimeMillis() / 1000;
    }
}