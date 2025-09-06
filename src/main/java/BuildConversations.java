import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;

public class BuildConversations {

	ArrayList<String> indexes = new ArrayList<String>();
	HashSet uniqIndexes = new HashSet();

	void buildConversations() {
		
		int convId = 1;
		
		for(int i = 0; i < MailsList.mailsList.size(); i++) {
			String conIndex = MailsList.mailsList.get(i).getConversationIndex().substring(0, 44); 
			indexes.add(conIndex);
			uniqIndexes.add(conIndex);
		}
		
		for(int i = 0; i < MailsList.mailsList.size(); i++) {
			String conIndex = MailsList.mailsList.get(i).getConversationIndex().substring(0, 44); 
			int occurrences = Collections.frequency(indexes, conIndex);
			if(conIndex.equals(MailsList.mailsList.get(i).getConversationIndex().substring(0, 44))){MailsList.mailsList.get(i).setConversationQty(occurrences);
			}
		}
		
		for(int i = 0; i < MailsList.mailsList.size(); i++) {
			
			if(uniqIndexes.contains(MailsList.mailsList.get(i).getConversationIndex().substring(0, 44))){
				String index = MailsList.mailsList.get(i).getConversationIndex().substring(0, 44);
				String topic = MailsList.mailsList.get(i).getConversationTopic();
				String whoStarted = "";
				String country = "";
				int freq = MailsList.mailsList.get(i).getConversationQty();
				String subject = MailsList.mailsList.get(i).getSubject();
				Date firstDate = new Date(1800, 01, 01);
				Date lastDate = new Date(1800, 01, 01);
				String isRead = "Read";
				String categories = "";
				String mostCateg = "";
				
				for(int j = 0; j < MailsList.mailsList.size(); j++) {
					if(index.equals(MailsList.mailsList.get(j).getConversationIndex().substring(0, 44))){
						if(firstDate.getTime() > MailsList.mailsList.get(j).getReceivedTime().getTime()){
							firstDate = MailsList.mailsList.get(j).getReceivedTime();
							whoStarted = MailsList.mailsList.get(j).getFrom();
					    	country = whoStarted.substring(whoStarted.lastIndexOf(".") + 1);
					    	if(whoStarted.indexOf('.') == (-1)){country = mailBoxGetter.defaultDomain;}
						}
					}
				}
				
				lastDate = firstDate;
				for(int g = 0; g < MailsList.mailsList.size(); g++) {
					if(index.equals(MailsList.mailsList.get(g).getConversationIndex().substring(0, 44))){
						if(firstDate.getTime() < MailsList.mailsList.get(g).getReceivedTime().getTime() && lastDate.getTime() < MailsList.mailsList.get(g).getReceivedTime().getTime()){
							lastDate = MailsList.mailsList.get(g).getReceivedTime();
						}
					}
				}
				
				for(int t = 0; t < MailsList.mailsList.size(); t++) {
					if(index.equals(MailsList.mailsList.get(t).getConversationIndex().substring(0, 44))){
						if(MailsList.mailsList.get(t).getReaded() == "Unread"){
							isRead = "Unread";
						}
					}
				}
				
				if(freq == 1){lastDate = firstDate;}
				
				ArrayList<String> categs = new ArrayList<String>();
				HashSet uniqCategs = new HashSet();
				for(int q = 0; q < MailsList.mailsList.size(); q++) {
					if(index.equals(MailsList.mailsList.get(q).getConversationIndex().substring(0, 44))){
						String category = MailsList.mailsList.get(q).getCategories();
						
						String[] array = category.split(";");
						for(int o=0; o < array.length; o++){
							String categ = array[o];
							categs.add(categ.trim());
						}
						
						for(int p=0; p < array.length; p++){
							String categ = array[p];
							uniqCategs.add(categ.trim());
						}
						
					}
				}
				
				int freqCaeteg = 0;

				Iterator iterator = uniqCategs.iterator(); 
				while (iterator.hasNext()){
						String cat = iterator.next().toString();
						int occurrences = Collections.frequency(categs, cat);
						
						if(categories.length() == 0){categories = categories + "" + cat;}
						else{categories = categories + "; " + cat;}
						
						if(occurrences > freqCaeteg && !cat.equals("")){mostCateg = cat;}
						if(freqCaeteg == occurrences&& !cat.equals("")){mostCateg = "Equals";}
						if(freqCaeteg < occurrences && !cat.equals("")){freqCaeteg = occurrences;}
				}
				
				uniqIndexes.remove(MailsList.mailsList.get(i).getConversationIndex().substring(0, 44));
				new MyConversation(convId, index, topic, whoStarted, country, subject, freq, firstDate, lastDate, isRead, categories, mostCateg);
				convId++;
			}
		}	
	}	
}
