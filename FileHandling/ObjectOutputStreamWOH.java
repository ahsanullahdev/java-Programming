 
package filehandling;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class ObjectOutputStreamWOH extends ObjectOutputStream 
{
    public ObjectOutputStreamWOH(FileOutputStream fos) throws IOException
    {
        super(fos);
    }

    @Override
    protected void writeStreamHeader() throws IOException 
    {
        
    }
    
     
}
