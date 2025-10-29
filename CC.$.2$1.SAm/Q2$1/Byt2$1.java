package CC.$.Q2$1;

import CC.COd.Finishd;
import CC.COd.Lin_DclAr;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

//import CC.$.Q2$1_LMNt.Q2$1;

public interface Byt2$1
//		extends Q2$1
{
	@Lin_DclAr @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=true)
	byte Byt2$1(byte A,byte B);

	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	default void Byt2$1(
		byte[] A,
		byte[] B,
		byte[] Ret)
	{
		for(int IndX=0;
			IndX<A.length;
			IndX+=1)
		{
			Ret[IndX]=(byte)(
			A[IndX]&
			B[IndX]);
		}
	}
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		default byte[] Byt2$1(
			byte[] A,
			byte[] B)
		{
			byte[] Rsult=new byte[A.length];

			Byt2$1(A,B,Rsult);

			return Rsult;
		}
}