package PBL;
import static com.raylib.Raylib.*;
import static com.raylib.Colors.*;
import static PBL.Global_Data.Signal_State.*;
import PBL.Global_Data.Signal_State;

class Sprite
{
	Texture yellow_light;
	Texture red_light;
	Texture green_light;
	Texture neutral;

	Texture tv_red;
	Texture tv_green;
	Texture tv_yellow;

	Rectangle source_y = new Rectangle().x(0).y(0).width(0).height(0);
	Rectangle source_r = new Rectangle().x(0).y(0).width(0).height(0);
	Rectangle source_g = new Rectangle().x(0).y(0).width(0).height(0);
	Rectangle source_n = new Rectangle().x(0).y(0).width(0).height(0);

	Rectangle source_tvr = new Rectangle().x(0).y(0).width(0).height(0);
	Rectangle source_tvy = new Rectangle().x(0).y(0).width(0).height(0);
	Rectangle source_tvg = new Rectangle().x(0).y(0).width(0).height(0);


	Rectangle destination = new Rectangle().x(0).y(0).width(0).height(0);

	Vector2 position = new Vector2().x(0).y(0);

	public Sprite(String loc1, String loc2, String loc3, String loc4, String loc5, String loc6, String loc7)
	{
		this.red_light = LoadTexture(loc1);
		this.yellow_light = LoadTexture(loc2);
		this.green_light = LoadTexture(loc3);
		this.neutral = LoadTexture(loc4);
		this.tv_red = LoadTexture(loc5);
		this.tv_yellow = LoadTexture(loc6);
		this.tv_green = LoadTexture(loc7);

		this.source_y.width(this.yellow_light.width()).height(this.yellow_light.height());
		this.source_r.width(this.red_light.width()).height(this.red_light.height());
		this.source_g.width(this.green_light.width()).height(this.green_light.height());
		this.source_n.width(this.neutral.width()).height(this.neutral.height());
		this.source_tvr.width(this.tv_red.width()).height(this.tv_red.height());
		this.source_tvy.width(this.tv_yellow.width()).height(this.tv_yellow.height());
		this.source_tvg.width(this.tv_green.width()).height(this.tv_green.height());
	}

	public void Set_Dest(int quad)
	{	if(quad == 11)
		{
			destination.x(0).y(0).width(GetRenderWidth()*0.25f).height(GetRenderHeight()*0.5f);
		}
		if(quad == 21)
		{
			destination.x(0).y(GetRenderHeight()*0.5f).width(GetRenderWidth()*0.25f).height(GetRenderHeight()*0.5f);
		}
		if(quad == 12)
		{
			destination.x(GetRenderWidth()*0.25f).y(0).width(GetRenderWidth()*0.25f).height(GetRenderHeight()*0.5f);
		}
		if(quad == 22)
		{
			destination.x(GetRenderWidth()*0.25f).y(GetRenderHeight()*0.5f).width(GetRenderWidth()*0.25f).height(GetRenderHeight()*0.5f);
		}

	}





	public void Render(Signal_State color)
	{
		if(color.equals(yellow))
		{
			DrawTexturePro(this.yellow_light, this.source_y, this.destination, this.position, 0f, WHITE);
			DrawTexturePro(this.tv_yellow, this.source_tvy, Global_Data.tv_dest, this.position, 0f, WHITE);

		}
		if(color.equals(red))
		{
			DrawTexturePro(this.red_light, this.source_r, this.destination, this.position, 0f, WHITE);
			DrawTexturePro(this.tv_red, this.source_tvr, Global_Data.tv_dest, this.position, 0f, WHITE);
		}
		if(color.equals(green))
		{
			DrawTexturePro(this.green_light, this.source_g, this.destination, this.position, 0f, WHITE);
			DrawTexturePro(this.tv_green, this.source_tvg, Global_Data.tv_dest, this.position, 0f, WHITE);
		}
		if(color.equals(OFF))
		{
			DrawTexturePro(this.neutral, this.source_n, this.destination, this.position, 0f, WHITE);
		}

		
	}



	public void Unload()
	{
		UnloadTexture(this.yellow_light);
		UnloadTexture(this.green_light);
		UnloadTexture(this.red_light);
		UnloadTexture(this.neutral);
	}
}
