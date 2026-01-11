package PBL;
import static com.raylib.Raylib.*;
import static com.raylib.Colors.*;
import static PBL.Global_Data.Signal_State.*;
import PBL.Global_Data.Signal_State;

class Rendering
{

	Sprite signal_north = new Sprite(Global_Data.loc_red, Global_Data.loc_yellow, Global_Data.loc_green,Global_Data.loc_neutral, Global_Data.loc_north_red, Global_Data.loc_north_yellow, Global_Data.loc_north_green);
	Sprite signal_south = new Sprite(Global_Data.loc_red, Global_Data.loc_yellow, Global_Data.loc_green,Global_Data.loc_neutral, Global_Data.loc_south_red, Global_Data.loc_south_yellow, Global_Data.loc_south_green);
	Sprite signal_east = new Sprite(Global_Data.loc_red, Global_Data.loc_yellow, Global_Data.loc_green,Global_Data.loc_neutral, Global_Data.loc_east_red, Global_Data.loc_east_yellow, Global_Data.loc_east_green);
	Sprite signal_west = new Sprite(Global_Data.loc_red, Global_Data.loc_yellow, Global_Data.loc_green,Global_Data.loc_neutral, Global_Data.loc_west_red, Global_Data.loc_west_yellow, Global_Data.loc_west_green);

	public void Init()
	{
		
		Global_Data.Init_TV();
	}
	
	public void Draw_Borders()
	{
		
		Vector2 split_start = new Vector2().x(GetRenderWidth()*0.6f).y(0);
		Vector2 split_end = new Vector2().x(GetRenderWidth()*0.6f).y(GetRenderHeight());

		Vector2 half_split_start = new Vector2().x(GetRenderWidth()*0.3f).y(0);
		Vector2 half_split_end = new Vector2().x(GetRenderWidth()*0.3f).y(GetRenderHeight());

		Vector2 half_split2_start = new Vector2().x(0).y(GetRenderHeight()*0.5f);
		Vector2 half_split2_end = new Vector2().x(GetRenderWidth()*0.6f).y(GetRenderHeight()*0.5f);

		DrawLineEx(split_start, split_end, 5f, DARKGRAY);
		DrawLineEx(half_split2_start, half_split2_end, 5f, DARKGRAY);
		DrawLineEx(half_split_start, half_split_end, 5f, DARKGRAY);

	}

	public void Position_Update()
	{
		DrawTexturePro(Global_Data.top_view, Global_Data.source_tv, Global_Data.tv_dest, Global_Data.pos, 0f, WHITE);
		this.signal_north.Set_Dest(11);
		this.signal_south.Set_Dest(21);
		this.signal_east.Set_Dest(12);
		this.signal_west.Set_Dest(22);
		Global_Data.Upd_Dest();
	}




	public void Auto_Update()
	{
		if(!Global_Data.begin_flag)
		{
			this.signal_north.Render(OFF);
			this.signal_south.Render(OFF);
			this.signal_east.Render(OFF);
			this.signal_west.Render(OFF);
			return;
		}


		this.signal_north.Render(Global_Data.N_Light);
		this.signal_south.Render(Global_Data.S_Light);
		this.signal_east.Render(Global_Data.E_Light);
		this.signal_west.Render(Global_Data.W_Light);

		Timer_Display(true);

	}

	public void Timer_Display(boolean permission)

	{
		if (!permission)
			return;

		String north_timer = String.format(" %.2f", Global_Data.n_timer);
		String south_timer = String.format("%.2f", Global_Data.s_timer);
		String east_timer = String.format("%.2f",  Global_Data.e_timer);
		String west_timer = String.format(" %.2f",  Global_Data.w_timer);

		DrawText(north_timer, (int)(GetRenderWidth()*0.1f), (int)(GetRenderHeight()*0.4f), 20, WHITE);
		DrawText(south_timer, (int)(GetRenderWidth()*0.1f), (int)(GetRenderHeight()*0.8f), 20, WHITE);
		DrawText(east_timer, (int)(GetRenderWidth()*0.26f), (int)(GetRenderHeight()*0.4f), 20, WHITE);
		DrawText(west_timer, (int)(GetRenderWidth()*0.26f), (int)(GetRenderHeight()*0.8f), 20, WHITE);

		
	}
		


	public void Manual_Update()
	{
		Timer_Display(false);

		DrawTexturePro(Global_Data.top_view, Global_Data.source_tv, Global_Data.tv_dest, Global_Data.pos, 0f, WHITE);
		
		Signal_State nl = Global_Data.NM_Light;
		Signal_State sl = Global_Data.SM_Light;
		Signal_State el = Global_Data.EM_Light;
		Signal_State wl = Global_Data.WM_Light;

		this.signal_north.Render(nl);

		this.signal_south.Render(sl);

		this.signal_east.Render(el);

		this.signal_west.Render(wl);
	}
	
	public void Cleanup()
	{
		this.signal_north.Unload();
		this.signal_south.Unload();
		this.signal_east.Unload();
		this.signal_west.Unload();
	}
		
}

