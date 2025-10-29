package CC.$.Q2$1;

import CC.COd.Finishd;
import CC.COd.Lin_DclAr;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

//import CC.$.Q2$1_LMNt.Q2$1;

public interface Bool2$1
//	extends Q2$1
{
	@Lin_DclAr @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=true)
	boolean Bool2$1(boolean A,boolean B);

	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	default void Bool2$1(
		boolean[] A,
		boolean[] B,
		boolean[] Rsult)
	{
		for(int IndX=0;
			IndX<A.length;
			IndX+=1)
		{
			Rsult[IndX]=Bool2$1(
			A[IndX],
			B[IndX]);
		}
	}
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		default boolean[] Bool2$1(
			boolean[] A,
			boolean[] B)
		{
			boolean[] Rsult=new boolean[A.length];

			Bool2$1(A,B,Rsult);

			return Rsult;
		}
}