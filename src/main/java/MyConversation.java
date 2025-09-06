import java.util.Date;

public class MyConversation {

	private int id;
	private String conversationIndex;
	private String conversationTopic;
	private String subject;
	private String whoStarted;
	private String coutry;
	private Date firstMailTime;
	private Date lastMailTime;
	private String categories;
	private String mostCategory;
	private String readed;
	private int conversationQty;
	
	MyConversation( int idFromConv,
			String conversationIndexfromConv, 
			String conversationTopicFromConv,
			String whoStartedFromConv,
			String coutryFromConv,
			String subjectFromConv,
			int convQtyFromConv,
			Date firstMailTimeFromConv,
			Date LastMailTimeFromConv,
			String readedFromConv, 
			String categoriesFromConv,
			String mostCategoriesFromConv) {
		
		
		id = idFromConv;
		conversationIndex = conversationIndexfromConv;
		conversationTopic = conversationTopicFromConv;
		whoStarted = whoStartedFromConv;
		coutry = coutryFromConv;
		subject = subjectFromConv;
		conversationQty = convQtyFromConv;
		firstMailTime = firstMailTimeFromConv;
		lastMailTime = LastMailTimeFromConv;
		readed = readedFromConv;
		categories = categoriesFromConv;
		mostCategory = mostCategoriesFromConv;

		MailsList.conversationList.add(this);
		
	}
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getConversationIndex() {
		return conversationIndex;
	}

	public void setConversationIndex(String conversationIndex) {
		this.conversationIndex = conversationIndex;
	}

	public String getConversationTopic() {
		return conversationTopic;
	}

	public void setConversationTopic(String conversationTopic) {
		this.conversationTopic = conversationTopic;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public String getWhoStarted() {
		return whoStarted;
	}

	public void setWhoStarted(String whoStarted) {
		this.whoStarted = whoStarted;
	}

	public Date getFirstMailTime() {
		return firstMailTime;
	}

	public void setFirstMailTime(Date firstMailTime) {
		this.firstMailTime = firstMailTime;
	}

	public Date getLastMailTime() {
		return lastMailTime;
	}

	public void setLastMailTime(Date lastMailTime) {
		this.lastMailTime = lastMailTime;
	}

	public String getCategories() {
		return categories;
	}

	public void setCategories(String categories) {
		this.categories = categories;
	}

	public String getMostCategory() {
		return mostCategory;
	}

	public void setMostCategory(String mostCategory) {
		this.mostCategory = mostCategory;
	}

	public String getReaded() {
		return readed;
	}

	public void setReaded(String readed) {
		this.readed = readed;
	}

	public int getConversationQty() {
		return conversationQty;
	}

	public void setConversationQty(int conversationQty) {
		this.conversationQty = conversationQty;
	}
	
	public String getCoutry() {
		return coutry;
	}

	public void setCoutry(String coutry) {
		this.coutry = coutry;
	}
	
}
