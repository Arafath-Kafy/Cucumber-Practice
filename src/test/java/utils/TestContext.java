package utils;

import java.util.HashMap;
import java.util.Map;

public class TestContext {

    private static final ThreadLocal<Map<String,String>>
            data = ThreadLocal.withInitial(HashMap::new);

    public static void setData(Map<String,String> row){

        data.set(row);
    }

    public static String get(String column){

        return data.get().get(column);
    }

    public static void clear(){

        data.remove();
    }
}