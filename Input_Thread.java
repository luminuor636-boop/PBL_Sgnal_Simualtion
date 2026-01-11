package PBL;
import static com.raylib.Raylib.*;
import static com.raylib.Colors.*;
import java.util.Scanner;
import java.util.ArrayList;
import static PBL.Global_Data.Signal_State.*;
import PBL.Global_Data.Signal_State;

class Input_Thread
{
	static Thread Input = new Thread(() -> 
	{
		System.out.println("Input Thread Started.");
        	Scanner sc = new Scanner(System.in);
        	while(true) 
		{
			
            
			System.out.print("Enter Command: ");
			if (sc.hasNextLine()) 
			{
				Global_Data.command = sc.nextLine();
				

                		

                		System.out.println("Command Recieved ");
                		if (Global_Data.command.equals("halt"))
				{
					Global_Data.halt = true;
					break;
				}

				if (Global_Data.command.equals("start"))
				{
					Global_Data.paused = false;
					Global_Data.begin_flag = true;
				}

                		if (Global_Data.command.equals("pause"))
					Global_Data.paused = true;

					
                		if (Global_Data.command.equals("unpause"))
					Global_Data.paused = false;

				if (Manual_Command_Parser())
					Global_Data.activate_manual_override = true;

				if (Global_Data.command.equals("cancel override"))
				{
					Revert_Signals();
					Global_Data.activate_manual_override = false;
				}

				
			}
		}
	});

	public static void Start_Input_Thread()
	{
		Input.start();
	}

	public static void Revert_Signals()
	{
		Global_Data.N_Light = OFF;
		Global_Data.S_Light = OFF;
		Global_Data.E_Light = OFF;
		Global_Data.W_Light = OFF;
	}


	public static boolean Manual_Command_Parser() 
	{
		String input = Global_Data.command;
    
		if (input == null || input.trim().isEmpty())
        		return false;
    

    		String[] parts = input.trim().split("\\s+");

    		if (parts.length != 2) 
        		return false;
    

    		String firstWord = parts[0];
    		String secondWord = parts[1];

    	   	Signal_State selected_state;

    		if (firstWord.equalsIgnoreCase("Red")) 
			selected_state = red;

    		else if (firstWord.equalsIgnoreCase("Green")) 
			selected_state = green;

    		else if (firstWord.equalsIgnoreCase("Yellow")) 
			selected_state = yellow;

    		else if (firstWord.equalsIgnoreCase("Neutral")) 
			selected_state = OFF;

    		else 
			return false; 

    		if (secondWord.length() > 4) 
        		return false;
    

    		boolean hasN = false;
    		boolean hasS = false;
    		boolean hasE = false;
    		boolean hasW = false;

    		for (char c : secondWord.toCharArray())
		{
        		switch (c) 
			{
            			case 'N':
                			if (hasN) 
						return false;
                			hasN = true;
                			break;
            			case 'S':
                			if (hasS) 
						return false;
                			hasS = true;
                			break;
            			case 'E':
                			if (hasE) 
						return false;
                			hasE = true;
                			break;
            			case 'W':
                			if (hasW) 
						return false;
                			hasW = true;
                			break;
            			default:
                			return false; 
        		}
    		}

		if(hasN)
			Global_Data.NM_Light = selected_state ;
		
		if(hasS)
			Global_Data.SM_Light = selected_state;

		if(hasE)
			Global_Data.EM_Light = selected_state;

		if(hasW)
			Global_Data.WM_Light = selected_state;


    		return true;
	}
	


	


}
