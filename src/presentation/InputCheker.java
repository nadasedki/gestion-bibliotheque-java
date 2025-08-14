package presentation;

public class InputCheker {
	
	
	private static final String[] mainMenuChoicesList = {"1", "2", "3", "4", "5", "6","7"};
	 
	private static final String[] BlacklistMenuChoicesList = {"1", "2", "3", "4", "5","6"};
	private static final String[] EmpreintMenuChoicesList = {"1", "2", "3", "4", "5"};
	
	private static final String[] ObjcontrolMenuChoicesList = {"1", "2", "3", "4"};
	private static final String[] ComptableMenuChoicesList = {"1", "2"};
	private static final String[] afficheMenuChoicesList = {"1", "2","3"};
	private static final String[] affichMenuesList = {"1", "2","3","4"};
	public static boolean validEmpreintMenuChoice(String choice) {
        for (String s: EmpreintMenuChoicesList)
            if (s.equals(choice))
                return true;
        return false;
    }public static boolean validaffichMenuChoice(String choice) {
        for (String s:  afficheMenuChoicesList )
            if (s.equals(choice))
                return true;
        return false;
    }
	
	public static boolean validComptableMenuChoice(String choice) {
        for (String s: ComptableMenuChoicesList)
            if (s.equals(choice))
                return true;
        return false;
    }
	
	public static boolean validObjcontrolMenuChoice(String choice) {
        for (String s:ObjcontrolMenuChoicesList)
            if (s.equals(choice))
                return true;
        return false;
    }
	public static boolean validBlacklistMenuChoice(String choice) {
        for (String s: BlacklistMenuChoicesList)
            if (s.equals(choice))
                return true;
        return false;
    }
	
	public static boolean validMainMenuChoice(String choice) {
	        for (String s: mainMenuChoicesList)
	            if (s.equals(choice))
	                return true;
	        return false;
	    }
	public static boolean validaffichMenueChoice(String choice) {
		for (String s: affichMenuesList)
            if (s.equals(choice))
                return true;
        return false;
	}
}
