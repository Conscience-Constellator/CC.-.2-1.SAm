package CC.$.Q2$1;

import CC.COd.Finishd;
import CC.COd.Lin_DclAr;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

//import CC.$.Q2$1_LMNt.Q2$1;

public interface Short2$1
//	extends Q2$1
{
	@Lin_DclAr @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=true)
	short Short2$1(short A,short B);

	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	default void Short2$1(
		short[] A,
		short[] B,
		short[] Rsult)
	{
		for(int IndX=0;
			IndX<A.length;
			IndX+=1)
		{
			Rsult[IndX]=(short)(
			A[IndX]&
			B[IndX]);
		}
	}
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		default short[] Short2$1(
			short[] A,
			short[] B)
		{
			short[] Rsult=new short[A.length];

			Short2$1(A,B,Rsult);

			return Rsult;
		}
}