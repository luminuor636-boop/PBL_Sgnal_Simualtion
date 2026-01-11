package PBL;
import static com.raylib.Raylib.*;
import static com.raylib.Colors.*;
import java.util.Scanner;
import java.util.ArrayList;
import static PBL.Global_Data.Signal_State.*;
import PBL.Global_Data.Signal_State;
public class Main 
{
	static boolean flag = true;
	static Rendering scene;
	public static void main(String[] args)
	{
		int x = 700;
		int y = 800;
		SetTargetFPS(Global_Data.updates_per_second);
		SetConfigFlags(FLAG_WINDOW_RESIZABLE);
		InitWindow(x,y,"Test");
		x = GetRenderWidth();
		y = GetRenderHeight();

		scene = new Rendering();

		scene.Init();

	
		Input_Thread.Start_Input_Thread();

		Timer_Thread.Start_Time_Thread();

		while(!WindowShouldClose() && !Global_Data.halt)
		{
			flag = false;
			BeginDrawing();
			ClearBackground(BLACK);

			scene.Position_Update();



			scene.Auto_Update();

			if(Global_Data.activate_manual_override)
				scene.Manual_Update();



			EndDrawing();
			
		}

		scene.Cleanup();
		CloseWindow();

	}

	



	



}

