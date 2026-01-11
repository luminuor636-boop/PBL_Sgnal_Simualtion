package PBL;
import static com.raylib.Raylib.*;
import static com.raylib.Colors.*;
import static PBL.Global_Data.Signal_State.*;
import PBL.Global_Data.Signal_State;

class Timer_Thread
{
	static Signal_Logic counter_n = new Signal_Logic();
	static Signal_Logic counter_s = new Signal_Logic();
	static Signal_Logic counter_e = new Signal_Logic();
	static Signal_Logic counter_w = new Signal_Logic();



 	public static void Set_Offsets()
	{
		counter_s.Offset(12.5f);
		counter_e.Offset(25.0f);
		counter_w.Offset(37.5f);

		counter_n.Post_Offset(25.5f);
		counter_s.Post_Offset(25.5f);
		counter_e.Post_Offset(25.5f);
		counter_w.Post_Offset(25.5f);

	}
	
	public static void Pause()
	{
		boolean p = Global_Data.paused;
		counter_n.Pause(p);
		counter_s.Pause(p);
		counter_e.Pause(p);
		counter_w.Pause(p);
	}

	public static void Update_Timers()
	{
		Global_Data.n_timer = counter_n.Countdown();
		Global_Data.s_timer = counter_s.Countdown();
		Global_Data.e_timer = counter_e.Countdown();
		Global_Data.w_timer = counter_w.Countdown();
	}

	public static void Update_Lights()
	{
		Global_Data.N_Light = counter_n.Update();
		Global_Data.S_Light = counter_s.Update();
		Global_Data.E_Light = counter_e.Update();
		Global_Data.W_Light = counter_w.Update();
	}

	static Thread Time_Keeper = new Thread(() -> 
	{
		Set_Offsets();
		

        	while (true)
        	{
            		long start_time = System.currentTimeMillis();

            		Update_Timers();
            		Update_Lights();
            		Pause();

            		long elapsed_time = System.currentTimeMillis() - start_time;
            
            		long wait_time = Global_Data.optimal_time - elapsed_time;

            		if (wait_time > 0)
			{
				try
				{
                    			Thread.sleep(wait_time);
				} catch(InterruptedException e)
				{
					e.printStackTrace();
				}
			}

			if(Global_Data.halt)
				break;
                
            	}
        
    	});	

	public static void Start_Time_Thread()
	{
		Time_Keeper.start();
	}

}




	
