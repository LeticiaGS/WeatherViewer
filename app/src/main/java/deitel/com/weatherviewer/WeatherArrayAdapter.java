package deitel.com.weatherviewer;
// WeatherArrayAdapter.java
// An ArrayAdapter for displaying a List<Weather>'s elements in a ListView

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.AsyncTask;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public class WeatherArrayAdapter extends ArrayAdapter<Weather> {
    private final Map<String, Bitmap> bitmaps = new HashMap<>();

    public WeatherArrayAdapter(Context context, List<Weather> forecast) {
        super(context, -1, forecast); // -1 indica que usaremos um layout customizado
    }

    private static class ViewHolder {
        ImageView conditionImageView;
        TextView dayTextView;
        TextView lowTextView;
        TextView hiTextView;
        TextView humidityTextView;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        // Obtém o objeto Weather para a posição especificada
        Weather day = getItem(position);

        ViewHolder viewHolder; // Objeto que contém referências aos Views do item

        // Verifica se a View está sendo reutilizada
        if (convertView == null) {
            // Se não houver View para reutilizar, infla o layout list_item.xml
            viewHolder = new ViewHolder();
            LayoutInflater inflater = LayoutInflater.from(getContext());
            convertView = inflater.inflate(R.layout.list_item, parent, false);

            // Obtém referências aos Views e armazena no ViewHolder
            viewHolder.conditionImageView =
                    (ImageView) convertView.findViewById(R.id.conditionImageView);
            viewHolder.dayTextView =
                    (TextView) convertView.findViewById(R.id.dayTextView);
            viewHolder.lowTextView =
                    (TextView) convertView.findViewById(R.id.lowTextView);
            viewHolder.hiTextView =
                    (TextView) convertView.findViewById(R.id.hiTextView);
            viewHolder.humidityTextView =
                    (TextView) convertView.findViewById(R.id.humidityTextView);

            // Armazena o objeto ViewHolder na tag da View para reutilização
            convertView.setTag(viewHolder);
        } else { // View está sendo reutilizada
            // Obtém o objeto ViewHolder armazenado na tag da View
            viewHolder = (ViewHolder) convertView.getTag();
        }

        // Se o ícone da condição climática já foi baixado, use o Bitmap em cache
        if (bitmaps.containsKey(day.iconURL)) {
            viewHolder.conditionImageView.setImageBitmap(bitmaps.get(day.iconURL));
        } else {
            // Caso contrário, inicie um AsyncTask para baixar o ícone
            new LoadImageTask(viewHolder.conditionImageView).execute(day.iconURL);
        }

        // Define o texto nos TextViews
        Context context = getContext();

        // dayTextView: Dia da semana e descrição
        viewHolder.dayTextView.setText(context.getString(R.string.day_description,
                day.dayOfWeek, day.description));

        // lowTextView: Temperatura mínima
        viewHolder.lowTextView.setText(context.getString(R.string.low_temp,
                day.minTemp));

        // hiTextView: Temperatura máxima
        viewHolder.hiTextView.setText(context.getString(R.string.high_temp,
                day.maxTemp));

        // humidityTextView: Umidade
        viewHolder.humidityTextView.setText(context.getString(R.string.humidity,
                day.humidity));

        return convertView;
    }

    // Classe interna para baixar a imagem da condição climática
    private class LoadImageTask extends AsyncTask<String, Void, Bitmap> {
        private final ImageView imageView;
        private String url;

        public LoadImageTask(ImageView imageView) {
            this.imageView = imageView;
        }

        // Baixa a imagem em segundo plano
        @Override
        protected Bitmap doInBackground(String... params) {
            url = params[0];
            try {
                HttpURLConnection connection = (HttpURLConnection) (new URL(url)).openConnection();
                InputStream inputStream = connection.getInputStream();
                Bitmap bitmap = BitmapFactory.decodeStream(inputStream);
                inputStream.close();
                return bitmap;
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }

        @Override
        protected void onPostExecute(Bitmap bitmap) {
            if (bitmap != null) {
                bitmaps.put(url, bitmap); // Armazena em cache
                imageView.setImageBitmap(bitmap); // Define a imagem
            }
        }
    }
}