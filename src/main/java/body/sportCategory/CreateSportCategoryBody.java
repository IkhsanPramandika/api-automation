package body.sportCategory;

import org.json.JSONObject;
import utils.Utils;

public class CreateSportCategoryBody {

    public JSONObject getBody() {
        JSONObject body = new JSONObject();
        body.put("name", "Category " + Utils.generateRandomTitle());
        return body;
    }
}