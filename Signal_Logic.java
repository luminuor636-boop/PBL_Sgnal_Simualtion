package PBL;
import static com.raylib.Raylib.*;
import static com.raylib.Colors.*;
import static PBL.Global_Data.Signal_State.*;
import PBL.Global_Data.Signal_State;

class Signal_Logic
{
	float timer = 0.0f;
	float green_timer = 10.0f;
	float yellow_timer = 2.0f;
	float red_timer = 12.0f;
	float total_time = 0.0f;

	static float dt = 1.0f/Global_Data.updates_per_second;

	float countdown;

	public Signal_Logic()
	{
		this.total_time = this.green_timer + this.yellow_timer + this.red_timer;
	}

	public Signal_State Update()
	{
		

		this.timer = this.timer + dt;

		if(this.timer >= this.total_time)
		{
			this.timer = this.timer%this.total_time;
		}

	
		if(this.timer < 0)
			return red;
		if (this.timer >= 0 && this.timer < green_timer)
			return green;
		if(this.timer >= green_timer && this.timer < (green_timer + yellow_timer))
			return yellow;
		
		
		return red;
	}

	void Reset()
	{
		this.timer = 0.0f;
	}

	void Offset(float o)
	{
		if(o < 0.0f)
			o = -o;

		this.Reset();
		this.timer = this.timer - o;
	}

	void Post_Offset(float o)
	{
		if(o < 0.0f)
			o = -o;
		this.total_time += o;
	}

	void Pause( boolean permission)
	{

		if(permission)
		{
			this.timer = this.timer - dt;
		}
	}

	float Countdown()
	{
		float timeRemaining = 0.0f;

        
        	if (this.timer < 0) 
            		return -this.timer;
        

        	if (this.timer < green_timer) 
            		timeRemaining = green_timer - this.timer;
        
        	else if (this.timer < (green_timer + yellow_timer))
            		timeRemaining = (green_timer + yellow_timer) - this.timer;
        	else 
			timeRemaining = total_time - this.timer;
        

        
        	return timeRemaining;
    	}
}




		





		
