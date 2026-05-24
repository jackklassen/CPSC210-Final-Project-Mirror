package persistence;

//citation: working based on json serializtion demo: https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo

import org.json.JSONObject;

//allows for the jsonwriter to call each model by the name writable and know they have toJson

public interface Writeable {
    // EFFECTS: returns this as JSON object
    JSONObject toJson();
}
