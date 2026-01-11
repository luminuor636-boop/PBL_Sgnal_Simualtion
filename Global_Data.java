package PBL;
import static com.raylib.Raylib.*;
import static com.raylib.Colors.*;

public class Global_Data
{
	static String loc_red = "src/assets/red.png";
	static String loc_yellow = "src/assets/yellow.png";
	static String loc_green = "src/assets/green.png";
	static String loc_neutral = "src/assets/neutral.png";
	static String loc_south_red = "src/assets/south_red.png";
	static String loc_south_green = "src/assets/south_green.png";
	static String loc_south_yellow = "src/assets/south_yellow.png";
	static String loc_east_red = "src/assets/south_red.png";
	static String loc_east_yellow = "src/assets/east_yellow.png";
	static String loc_east_green = "src/assets/east_green.png";
	static String loc_west_red = "src/assets/west_red.png";
	static String loc_west_green = "src/assets/west_green.png";
	static String loc_west_yellow = "src/assets/west_yellow.png";
	static String loc_north_red = "src/assets/north_red.png";
	static String loc_north_yellow = "src/assets/north_yellow.png";
	static String loc_north_green = "src/assets/north_green.png";

	public enum Signal_State
	{
		red,
		yellow,
		green,
		OFF
	}


	static volatile String command = "placeholder";

	static volatile Signal_State N_Light = Signal_State.OFF;
	static volatile Signal_State W_Light = Signal_State.OFF;
	static volatile Signal_State E_Light = Signal_State.OFF;
	static volatile Signal_State S_Light = Signal_State.OFF;


	static volatile Signal_State NM_Light = Signal_State.OFF;
	static volatile Signal_State WM_Light = Signal_State.OFF;
	static volatile Signal_State EM_Light = Signal_State.OFF;
	static volatile Signal_State SM_Light = Signal_State.OFF;


	static volatile float n_timer;
	static volatile float s_timer;
	static volatile float e_timer;
	static volatile float w_timer;



	static Texture top_view;
	static Rectangle source_tv;
	static Rectangle tv_dest;
	static Vector2 pos;

	static volatile boolean paused = true;
	static volatile boolean activate_manual_override = false;
	static volatile boolean halt = false;
	static volatile boolean begin_flag = false;

        static int updates_per_second = 100; 
        static long optimal_time = 1000 / updates_per_second; 

	public static void Init_TV()
	{

		top_view = LoadTexture("src/assets/topviewf.png");
		source_tv = new Rectangle().x(0).y(0).width(top_view.width()).height(top_view.height());
		tv_dest = new Rectangle().x(GetRenderWidth()*0.5f).y(0).width(GetRenderWidth()*0.5f).height(GetRenderHeight()*0.5f);
		pos = new Vector2().x(0).y(0);
	}

	public static void Upd_Dest()
	{
		tv_dest = new Rectangle().x(GetRenderWidth()*0.5f).y(0).width(GetRenderWidth()*0.5f).height(GetRenderHeight()*0.5f);
	}

}

