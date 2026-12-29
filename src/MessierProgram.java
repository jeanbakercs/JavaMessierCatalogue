import java.io.*;

public class MessierProgram {
    public static void main(String[] args) {
        Reader reader = null;
        try {
            reader = new BufferedReader(
                    new FileReader("Messier.txt"));
        } catch (IOException e) {
            e.printStackTrace();

        } finally {
            {
                if (reader != null) {
                    reader.close();
                }

            }
        catch(IOException)
                    {e.printStackTrace();

    }

        }
    }


