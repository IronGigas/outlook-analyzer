import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;

public class CategoryReportSeparated {

	public void categoryReportSe() {
		
		Ui.mailsText.setText("");
		Ui.convText.setText("");
		
		ArrayList<String> categs = new ArrayList<String>();
		HashSet uniqCategs = new HashSet();
		
		for(int i = 0; i < MailsList.mailsList.size(); i++) {
			String cat = MailsList.mailsList.get(i).getCategories(); 
			
			String[] array = cat.split(";");

			if(cat.equals(""))categs.add("Empty Category");
			else for(int o=0; o < array.length; o++){
				String categ = array[o];
				categs.add(categ.trim());
			}

			
			if(cat.equals(""))uniqCategs.add("Empty Category");
			else for(int p=0; p < array.length; p++){
				String categ = array[p];
				uniqCategs.add(categ.trim());
			}
			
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
			
			if(cat.equals(""))convCategs.add("Empty Category");
			else for(int o=0; o < array.length; o++){
				String categ = array[o];
				convCategs.add(categ.trim());
			}
			
			if(cat.equals(""))uniqConvCategs.add("Empty Category");
			else for(int p=0; p < array.length; p++){
				String categ = array[p];
				uniqConvCategs.add(categ.trim());
			}
		}
		
		Iterator iteratorConv = uniqConvCategs.iterator(); 
		while (iteratorConv.hasNext()){
				String cat = iteratorConv.next().toString();
				int occurrences = Collections.frequency(convCategs, cat);
				Ui.convText.append(cat + ":  " + occurrences + "\n");
		}
	}
}
