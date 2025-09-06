import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;

public class CategoryReportUnseparated {

	public void categoryReportUn() {
		
		Ui.mailsText.setText("");
		Ui.convText.setText("");
		
		ArrayList<String> categs = new ArrayList<String>();
		HashSet uniqCategs = new HashSet();

		for(int i = 0; i < MailsList.mailsList.size(); i++) {
			String cat = MailsList.mailsList.get(i).getCategories(); 
			
			String[] array = cat.split(";");
			
			for(int q = 0;q<array.length;q++)
			{
			  array[q] = array[q].trim();
			}
			
			Arrays.sort(array);
	
			String fullCetgory = "";
			String uniqueFullCategory = "";

			if(cat.equals(""))categs.add("Empty Category");
			else for(int o=0; o < array.length; o++){
				String categ = array[o];
				if(o==0){fullCetgory = categ;}
				else {fullCetgory = fullCetgory + "; " + categ;}
			}
			if(!fullCetgory.equals("")){categs.add(fullCetgory.trim());}

			if(cat.equals(""))uniqCategs.add("Empty Category");
			else for(int p=0; p < array.length; p++){
				String categ = array[p];
				if(p==0){uniqueFullCategory = categ;}
				else {uniqueFullCategory = uniqueFullCategory + "; " + categ;}
			}
			if(!uniqueFullCategory.equals("")){uniqCategs.add(uniqueFullCategory.trim());}
			
		}
		
		Iterator iterator = uniqCategs.iterator(); 
		while (iterator.hasNext()){
				String cat = iterator.next().toString();
				int occurrences = Collections.frequency(categs, cat);
				Ui.mailsText.append(cat + ":  " + occurrences + "\n");
		}
		
		ArrayList<String> convCategs = new ArrayList<String>();
		HashSet uniqConvCategs = new HashSet();
		
		for(int i = 0; i < MailsList.conversationList.size(); i++) {
			String cat = MailsList.conversationList.get(i).getCategories(); 
			
			String[] array = cat.split(";");
			
			for(int q = 0;q<array.length;q++)
			{
			  array[q] = array[q].trim();
			}
			
			Arrays.sort(array);
			
			String fullCetgory = "";
			String uniqueFullCategory = "";
			
			
			if(cat.equals(""))convCategs.add("Empty Category");
			else for(int o=0; o < array.length; o++){
				String categ = array[o];
				if(o==0){fullCetgory = categ;}
				else {fullCetgory = fullCetgory + "; " + categ;}
			}
			if(!fullCetgory.equals("")){convCategs.add(fullCetgory.trim());}
			
			if(cat.equals(""))uniqConvCategs.add("Empty Category");
			else for(int p=0; p < array.length; p++){
				String categ = array[p];
				if(p==0){uniqueFullCategory = categ;}
				else {uniqueFullCategory = uniqueFullCategory + "; " + categ;}
			}
			if(!uniqueFullCategory.equals("")){uniqConvCategs.add(uniqueFullCategory.trim());}
		}
		
		Iterator iteratorConv = uniqConvCategs.iterator(); 
		while (iteratorConv.hasNext()){
				String cat = iteratorConv.next().toString();
				int occurrences = Collections.frequency(convCategs, cat);
				Ui.convText.append(cat + ":  " + occurrences + "\n");
		}
	}
}
