public import java.util.*;
import java.io.*;
import org.json.*;

public class MenuLoader {
    public static List<MenuItem> loadMenu(String filePath) throws IOException {
        String content = new String(Files.readAllBytes(new File(filePath).toPath()));
        JSONArray items = new JSONArray(content);
        List<MenuItem> menu = new ArrayList<>();

        for (int i = 0; i < items.length(); i++) {
            JSONObject obj = items.getJSONObject(i);
            menu.add(new MenuItem(
                obj.getString("name"),
                obj.getString("category"),
                obj.getDouble("price"),
                obj.getDouble("calories"),
                obj.getDouble("protein"),
                obj.getDouble("carbs"),
                obj.getDouble("fat")
            ));
        }
        return menu;
    }
} 