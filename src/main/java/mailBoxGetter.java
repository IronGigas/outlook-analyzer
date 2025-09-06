import java.io.FileNotFoundException;
import java.io.UnsupportedEncodingException;
import com.moyosoft.connector.com.ComponentObjectModelException;
import com.moyosoft.connector.exception.LibraryNotFoundException;
import com.moyosoft.connector.ms.outlook.Outlook;
import com.moyosoft.connector.ms.outlook.folder.FolderType;
import com.moyosoft.connector.ms.outlook.folder.FoldersCollection;
import com.moyosoft.connector.ms.outlook.folder.FoldersIterator;
import com.moyosoft.connector.ms.outlook.folder.OutlookFolder;

public class mailBoxGetter {
	
	public static String defaultDomain;

	public void getMailBoxes() throws FileNotFoundException, UnsupportedEncodingException {
	
	try{

	      Outlook outlookApplication = new Outlook();

	      FoldersCollection coll = outlookApplication.getFolders();
	      for(FoldersIterator it = coll.iterator(); it.hasNext();){
	        OutlookFolder folderz = (OutlookFolder) it.next();{
	        OutlookFolder fold = (OutlookFolder) folderz;
	        FoldersCollection innerColl = fold.getFolders();
	           	for(FoldersIterator it2 = innerColl.iterator(); it2.hasNext();)
	           		{
	                OutlookFolder folderzz = (OutlookFolder) it2.next();
	                	{
	                		OutlookFolder innFold = (OutlookFolder) folderzz;
	                        Ui.mailBoxList.addItem("" + innFold.getFolderPath());
	                	}
	           		}
	        	}
	      }
	      
	      OutlookFolder defaultFolder = outlookApplication.getDefaultFolder(FolderType.INBOX);
	      defaultDomain = defaultFolder.getFolderPath();
	      defaultDomain = defaultDomain.substring(defaultDomain.lastIndexOf(".") +1, defaultDomain.lastIndexOf("\\"));
	      if(defaultDomain.indexOf(' ') > (-1)){defaultDomain = defaultDomain.substring(0,defaultDomain.indexOf(" "));}
	      outlookApplication.dispose();
	    }
	    catch (ComponentObjectModelException ex)
	    {
	      System.out.println("COM error has occured: ");
	      ex.printStackTrace();
	    }
	    catch (LibraryNotFoundException ex)
	    {
	      System.out.println("The Java Outlook Library hasn't been found.");
	      ex.printStackTrace();
	    }
	  }
}

