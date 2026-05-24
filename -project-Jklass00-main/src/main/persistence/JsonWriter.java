package persistence;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;

import org.json.JSONObject;

//citation: working based on json serializtion demo: https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo
//writes the json representiation of books, reviews, and users to a file based on the destination String
public class JsonWriter {
    private static final int TAB = 4;
    private PrintWriter writer;
    private String destination;
    
    //EFFECT: Constructs writer to write into the destination file
    public JsonWriter(String destination) {
        this.destination = destination;
    }


    //MODIFIES: this
    //EFFECT: opens the connection to the file
    public void open() throws FileNotFoundException {
        writer = new PrintWriter(new File(destination));
    }

    //MODIFIES: this
    //EFFECT: writes the json of a writable object into a file
    public void write(Writeable writableObject) {
        JSONObject json = writableObject.toJson();
        saveToFile(json.toString(TAB));
    }

    //MODIFIES: this
    //EFFECT: closes the connection to the file
    public void close() {
        writer.close();
    }
    
    //MODIFIES: THIS.
    //EFFECT: saves the json data to the file
    public void saveToFile(String json) {
        writer.print(json);
    }

}
