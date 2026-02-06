package oOOO0O0O.oOO0oo;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactorySpi;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oOO.C8889OooO0Oo;
import oOOO0O0O.oOO.OooO0OO;
import oOOO0O0O.oOO000oo.BsUTWEAMAI;
import oOOO0O0O.oOO00OOO.OooOOO;
import oOOO0O0O.oOO0O.HISPj7KHQ7;
import oOOO0O0O.oOO0o0Oo.C9065BsUTWEAMAI;
import oOOO0O0O.oOO0o0Oo.C9066DxDJysLV5r;
import oOOO0O0O.oOO0o0Oo.C9072eyd3OXAZgV;
import oOOO0O0O.oOO0o0Oo.OyIbF7L6XB;
import oOOO0O0O.oOO0o0Oo.SJowARcXwM;
import oOOO0O0O.oOOO000o.R7N8DF4OVS;
import oOOO0O0O.oOOO000o.Wja3o2vx62;
import oOOO0O0O.oOOO000o.cWbN6pumKk;
import oOOO0O0O.oOOO000o.eyd3OXAZgV;
import org.bouncycastle.pqc.jcajce.provider.falcon.BCFalconPrivateKey;
import org.bouncycastle.pqc.jcajce.provider.falcon.BCFalconPublicKey;
import org.bouncycastle.pqc.jcajce.provider.lms.BCLMSPrivateKey;
import org.bouncycastle.pqc.jcajce.provider.lms.BCLMSPublicKey;
import org.bouncycastle.pqc.jcajce.provider.mceliece.BCMcElieceCCA2PrivateKey;
import org.bouncycastle.pqc.jcajce.provider.mceliece.BCMcElieceCCA2PublicKey;
import org.bouncycastle.pqc.jcajce.provider.mceliece.BCMcEliecePrivateKey;
import org.bouncycastle.pqc.jcajce.provider.mceliece.BCMcEliecePublicKey;
import org.bouncycastle.pqc.jcajce.provider.newhope.BCNHPrivateKey;
import org.bouncycastle.pqc.jcajce.provider.newhope.BCNHPublicKey;
import org.bouncycastle.pqc.jcajce.provider.picnic.BCPicnicPrivateKey;
import org.bouncycastle.pqc.jcajce.provider.picnic.BCPicnicPublicKey;
import org.bouncycastle.pqc.jcajce.provider.qtesla.BCqTESLAPrivateKey;
import org.bouncycastle.pqc.jcajce.provider.qtesla.BCqTESLAPublicKey;
import org.bouncycastle.pqc.jcajce.provider.rainbow.BCRainbowPrivateKey;
import org.bouncycastle.pqc.jcajce.provider.rainbow.BCRainbowPublicKey;
import org.bouncycastle.pqc.jcajce.provider.sphincs.BCSphincs256PrivateKey;
import org.bouncycastle.pqc.jcajce.provider.sphincs.BCSphincs256PublicKey;
import org.bouncycastle.pqc.jcajce.provider.sphincsplus.BCSPHINCSPlusPrivateKey;
import org.bouncycastle.pqc.jcajce.provider.sphincsplus.BCSPHINCSPlusPublicKey;
import org.bouncycastle.pqc.jcajce.provider.xmss.BCXMSSMTPrivateKey;
import org.bouncycastle.pqc.jcajce.provider.xmss.BCXMSSMTPublicKey;
import org.bouncycastle.pqc.jcajce.provider.xmss.BCXMSSPrivateKey;
import org.bouncycastle.pqc.jcajce.provider.xmss.BCXMSSPublicKey;

/* renamed from: oOOO0O0O.oOO0oo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C9153HISPj7KHQ7 extends KeyFactorySpi implements HISPj7KHQ7 {
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ C9153HISPj7KHQ7(int i) {
        this.HISPj7KHQ7 = i;
    }

    public final PrivateKey HISPj7KHQ7(BsUTWEAMAI bsUTWEAMAI) {
        switch (this.HISPj7KHQ7) {
            case 0:
                C8825OooOOO0 OooO0oO = bsUTWEAMAI.OooO0oO();
                OooO0oO.getClass();
                C9072eyd3OXAZgV OooO0Oo = C9072eyd3OXAZgV.OooO0Oo(OooO0oO);
                return new BCMcElieceCCA2PrivateKey(new Wja3o2vx62(OooO0Oo.OooO0o(), OooO0Oo.OooO0o0(), OooO0Oo.OooO0O0(), OooO0Oo.OooO0OO(), OooO0Oo.OooO0oO(), (String) null));
            case 1:
                C8825OooOOO0 OooO0oO2 = bsUTWEAMAI.OooO0oO();
                OooO0oO2.getClass();
                C9065BsUTWEAMAI OooO0OO = C9065BsUTWEAMAI.OooO0OO(OooO0oO2);
                return new BCMcEliecePrivateKey(new R7N8DF4OVS(OooO0OO.OooO0o0(), OooO0OO.OooO0Oo(), OooO0OO.OooO00o(), OooO0OO.OooO0O0(), OooO0OO.OooO0o(), OooO0OO.OooO0oO(), OooO0OO.OooO0oo()));
            case 2:
                return new BCFalconPrivateKey(bsUTWEAMAI);
            case 3:
                return new BCLMSPrivateKey(bsUTWEAMAI);
            case 4:
                return new BCNHPrivateKey(bsUTWEAMAI);
            case 5:
                return new BCPicnicPrivateKey(bsUTWEAMAI);
            case 6:
                return new BCqTESLAPrivateKey(bsUTWEAMAI);
            case 7:
                return new BCSphincs256PrivateKey(bsUTWEAMAI);
            case 8:
                SJowARcXwM OooO0OO2 = SJowARcXwM.OooO0OO(bsUTWEAMAI.OooO0oO());
                return new BCRainbowPrivateKey(OooO0OO2.OooO0Oo(), OooO0OO2.OooO00o(), OooO0OO2.OooO0o0(), OooO0OO2.OooO0O0(), OooO0OO2.OooO0oO(), OooO0OO2.OooO0o());
            case 9:
                return new BCSPHINCSPlusPrivateKey(bsUTWEAMAI);
            case 10:
                return new BCXMSSPrivateKey(bsUTWEAMAI);
            default:
                return new BCXMSSMTPrivateKey(bsUTWEAMAI);
        }
    }

    public final PublicKey Wja3o2vx62(OooOOO oooOOO) {
        switch (this.HISPj7KHQ7) {
            case 0:
                C9066DxDJysLV5r OooO0OO = C9066DxDJysLV5r.OooO0OO(oooOOO.OooO0o0());
                return new BCMcElieceCCA2PublicKey(new eyd3OXAZgV(OooO0OO.OooO0Oo(), OooO0OO.OooO0o0(), OooO0OO.OooO0O0(), C8368OooOo0o.OooOooO(OooO0OO.OooO00o()).eyd3OXAZgV()));
            case 1:
                C8825OooOOO0 OooO0o0 = oooOOO.OooO0o0();
                oOOO0O0O.oOO0o0Oo.R7N8DF4OVS r7n8df4ovs = OooO0o0 != null ? new oOOO0O0O.oOO0o0Oo.R7N8DF4OVS(C8827OooOOOo.OooOOO0(OooO0o0)) : null;
                return new BCMcEliecePublicKey(new cWbN6pumKk(r7n8df4ovs.OooO0O0(), r7n8df4ovs.OooO0OO(), r7n8df4ovs.OooO00o()));
            case 2:
                return new BCFalconPublicKey(oooOOO);
            case 3:
                return new BCLMSPublicKey(oooOOO);
            case 4:
                return new BCNHPublicKey(oooOOO);
            case 5:
                return new BCPicnicPublicKey(oooOOO);
            case 6:
                return new BCqTESLAPublicKey(oooOOO);
            case 7:
                return new BCSphincs256PublicKey(oooOOO);
            case 8:
                OyIbF7L6XB OooO0o02 = OyIbF7L6XB.OooO0o0(oooOOO.OooO0o0());
                return new BCRainbowPublicKey(OooO0o02.OooO0Oo(), OooO0o02.OooO00o(), OooO0o02.OooO0OO(), OooO0o02.OooO0O0());
            case 9:
                return new BCSPHINCSPlusPublicKey(oooOOO);
            case 10:
                return new BCXMSSPublicKey(oooOOO);
            default:
                return new BCXMSSMTPublicKey(oooOOO);
        }
    }

    public final PrivateKey engineGeneratePrivate(KeySpec keySpec) {
        switch (this.HISPj7KHQ7) {
            case 0:
                if (keySpec instanceof PKCS8EncodedKeySpec) {
                    try {
                        BsUTWEAMAI OooO0O0 = BsUTWEAMAI.OooO0O0(C8825OooOOO0.OooO0oo(((PKCS8EncodedKeySpec) keySpec).getEncoded()));
                        try {
                            if (oOOO0O0O.oOO0o0Oo.cWbN6pumKk.eyd3OXAZgV.OooO0oO(OooO0O0.OooO0Oo().OooO00o())) {
                                C9072eyd3OXAZgV OooO0Oo = C9072eyd3OXAZgV.OooO0Oo(OooO0O0.OooO0oO());
                                return new BCMcElieceCCA2PrivateKey(new Wja3o2vx62(OooO0Oo.OooO0o(), OooO0Oo.OooO0o0(), OooO0Oo.OooO0O0(), OooO0Oo.OooO0OO(), OooO0Oo.OooO0oO(), C8368OooOo0o.OooOooO(OooO0Oo.OooO00o()).eyd3OXAZgV()));
                            }
                            throw new InvalidKeySpecException("Unable to recognise OID in McEliece public key");
                        } catch (IOException unused) {
                            throw new InvalidKeySpecException("Unable to decode PKCS8EncodedKeySpec.");
                        }
                    } catch (IOException e) {
                        throw new InvalidKeySpecException("Unable to decode PKCS8EncodedKeySpec: " + e);
                    }
                } else {
                    throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + ".");
                }
            case 1:
                if (keySpec instanceof PKCS8EncodedKeySpec) {
                    try {
                        BsUTWEAMAI OooO0O02 = BsUTWEAMAI.OooO0O0(C8825OooOOO0.OooO0oo(((PKCS8EncodedKeySpec) keySpec).getEncoded()));
                        try {
                            if (oOOO0O0O.oOO0o0Oo.cWbN6pumKk.Wja3o2vx62.OooO0oO(OooO0O02.OooO0Oo().OooO00o())) {
                                C9065BsUTWEAMAI OooO0OO = C9065BsUTWEAMAI.OooO0OO(OooO0O02.OooO0oO());
                                return new BCMcEliecePrivateKey(new R7N8DF4OVS(OooO0OO.OooO0o0(), OooO0OO.OooO0Oo(), OooO0OO.OooO00o(), OooO0OO.OooO0O0(), OooO0OO.OooO0o(), OooO0OO.OooO0oO(), OooO0OO.OooO0oo()));
                            }
                            throw new InvalidKeySpecException("Unable to recognise OID in McEliece private key");
                        } catch (IOException unused2) {
                            throw new InvalidKeySpecException("Unable to decode PKCS8EncodedKeySpec.");
                        }
                    } catch (IOException e2) {
                        throw new InvalidKeySpecException("Unable to decode PKCS8EncodedKeySpec: " + e2);
                    }
                } else {
                    throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + ".");
                }
            case 2:
                if (keySpec instanceof PKCS8EncodedKeySpec) {
                    try {
                        return new BCFalconPrivateKey(BsUTWEAMAI.OooO0O0(C8825OooOOO0.OooO0oo(((PKCS8EncodedKeySpec) keySpec).getEncoded())));
                    } catch (Exception e3) {
                        throw new InvalidKeySpecException(e3.toString());
                    }
                } else {
                    throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + ".");
                }
            case 3:
                if (keySpec instanceof PKCS8EncodedKeySpec) {
                    try {
                        return new BCLMSPrivateKey(BsUTWEAMAI.OooO0O0(C8825OooOOO0.OooO0oo(((PKCS8EncodedKeySpec) keySpec).getEncoded())));
                    } catch (Exception e4) {
                        throw new InvalidKeySpecException(e4.toString(), e4);
                    }
                } else {
                    throw new InvalidKeySpecException("unsupported key specification: " + keySpec.getClass() + ".");
                }
            case 4:
                if (keySpec instanceof PKCS8EncodedKeySpec) {
                    try {
                        return new BCNHPrivateKey(BsUTWEAMAI.OooO0O0(C8825OooOOO0.OooO0oo(((PKCS8EncodedKeySpec) keySpec).getEncoded())));
                    } catch (Exception e5) {
                        throw new InvalidKeySpecException(e5.toString());
                    }
                } else {
                    throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + ".");
                }
            case 5:
                if (keySpec instanceof PKCS8EncodedKeySpec) {
                    try {
                        return new BCPicnicPrivateKey(BsUTWEAMAI.OooO0O0(C8825OooOOO0.OooO0oo(((PKCS8EncodedKeySpec) keySpec).getEncoded())));
                    } catch (Exception e6) {
                        throw new InvalidKeySpecException(e6.toString());
                    }
                } else {
                    throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + ".");
                }
            case 6:
                if (keySpec instanceof PKCS8EncodedKeySpec) {
                    try {
                        return new BCqTESLAPrivateKey(BsUTWEAMAI.OooO0O0(C8825OooOOO0.OooO0oo(((PKCS8EncodedKeySpec) keySpec).getEncoded())));
                    } catch (Exception e7) {
                        throw new InvalidKeySpecException(e7.toString());
                    }
                } else {
                    throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + ".");
                }
            case 7:
                if (keySpec instanceof PKCS8EncodedKeySpec) {
                    try {
                        return new BCSphincs256PrivateKey(BsUTWEAMAI.OooO0O0(C8825OooOOO0.OooO0oo(((PKCS8EncodedKeySpec) keySpec).getEncoded())));
                    } catch (Exception e8) {
                        throw new InvalidKeySpecException(e8.toString());
                    }
                } else {
                    throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + ".");
                }
            case 8:
                if (keySpec instanceof OooO0OO) {
                    return new BCRainbowPrivateKey((OooO0OO) keySpec);
                }
                if (keySpec instanceof PKCS8EncodedKeySpec) {
                    try {
                        return HISPj7KHQ7(BsUTWEAMAI.OooO0O0(C8825OooOOO0.OooO0oo(((PKCS8EncodedKeySpec) keySpec).getEncoded())));
                    } catch (Exception e9) {
                        throw new InvalidKeySpecException(e9.toString());
                    }
                } else {
                    throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + ".");
                }
            case 9:
                if (keySpec instanceof PKCS8EncodedKeySpec) {
                    try {
                        return new BCSPHINCSPlusPrivateKey(BsUTWEAMAI.OooO0O0(C8825OooOOO0.OooO0oo(((PKCS8EncodedKeySpec) keySpec).getEncoded())));
                    } catch (Exception e10) {
                        throw new InvalidKeySpecException(e10.toString());
                    }
                } else {
                    throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + ".");
                }
            case 10:
                if (keySpec instanceof PKCS8EncodedKeySpec) {
                    try {
                        return new BCXMSSPrivateKey(BsUTWEAMAI.OooO0O0(C8825OooOOO0.OooO0oo(((PKCS8EncodedKeySpec) keySpec).getEncoded())));
                    } catch (Exception e11) {
                        throw new InvalidKeySpecException(e11.toString());
                    }
                } else {
                    throw new InvalidKeySpecException("unsupported key specification: " + keySpec.getClass() + ".");
                }
            default:
                if (keySpec instanceof PKCS8EncodedKeySpec) {
                    try {
                        return new BCXMSSMTPrivateKey(BsUTWEAMAI.OooO0O0(C8825OooOOO0.OooO0oo(((PKCS8EncodedKeySpec) keySpec).getEncoded())));
                    } catch (Exception e12) {
                        throw new InvalidKeySpecException(e12.toString());
                    }
                } else {
                    throw new InvalidKeySpecException("unsupported key specification: " + keySpec.getClass() + ".");
                }
        }
    }

    public final PublicKey engineGeneratePublic(KeySpec keySpec) {
        switch (this.HISPj7KHQ7) {
            case 0:
                if (keySpec instanceof X509EncodedKeySpec) {
                    try {
                        OooOOO OooO0OO = OooOOO.OooO0OO(C8825OooOOO0.OooO0oo(((X509EncodedKeySpec) keySpec).getEncoded()));
                        try {
                            if (oOOO0O0O.oOO0o0Oo.cWbN6pumKk.eyd3OXAZgV.OooO0oO(OooO0OO.OooO00o().OooO00o())) {
                                C9066DxDJysLV5r OooO0OO2 = C9066DxDJysLV5r.OooO0OO(OooO0OO.OooO0o0());
                                return new BCMcElieceCCA2PublicKey(new eyd3OXAZgV(OooO0OO2.OooO0Oo(), OooO0OO2.OooO0o0(), OooO0OO2.OooO0O0(), C8368OooOo0o.OooOooO(OooO0OO2.OooO00o()).eyd3OXAZgV()));
                            }
                            throw new InvalidKeySpecException("Unable to recognise OID in McEliece private key");
                        } catch (IOException e) {
                            throw new InvalidKeySpecException(C2371HISPj7KHQ7.SJowARcXwM(e, new StringBuilder("Unable to decode X509EncodedKeySpec: ")));
                        }
                    } catch (IOException e2) {
                        throw new InvalidKeySpecException(e2.toString());
                    }
                } else {
                    throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + ".");
                }
            case 1:
                if (keySpec instanceof X509EncodedKeySpec) {
                    try {
                        OooOOO OooO0OO3 = OooOOO.OooO0OO(C8825OooOOO0.OooO0oo(((X509EncodedKeySpec) keySpec).getEncoded()));
                        try {
                            if (oOOO0O0O.oOO0o0Oo.cWbN6pumKk.Wja3o2vx62.OooO0oO(OooO0OO3.OooO00o().OooO00o())) {
                                C8825OooOOO0 OooO0o0 = OooO0OO3.OooO0o0();
                                oOOO0O0O.oOO0o0Oo.R7N8DF4OVS r7n8df4ovs = OooO0o0 != null ? new oOOO0O0O.oOO0o0Oo.R7N8DF4OVS(C8827OooOOOo.OooOOO0(OooO0o0)) : null;
                                return new BCMcEliecePublicKey(new cWbN6pumKk(r7n8df4ovs.OooO0O0(), r7n8df4ovs.OooO0OO(), r7n8df4ovs.OooO00o()));
                            }
                            throw new InvalidKeySpecException("Unable to recognise OID in McEliece public key");
                        } catch (IOException e3) {
                            throw new InvalidKeySpecException(C2371HISPj7KHQ7.SJowARcXwM(e3, new StringBuilder("Unable to decode X509EncodedKeySpec: ")));
                        }
                    } catch (IOException e4) {
                        throw new InvalidKeySpecException(e4.toString());
                    }
                } else {
                    throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + ".");
                }
            case 2:
                if (keySpec instanceof X509EncodedKeySpec) {
                    try {
                        return new BCFalconPublicKey(OooOOO.OooO0OO(((X509EncodedKeySpec) keySpec).getEncoded()));
                    } catch (Exception e5) {
                        throw new InvalidKeySpecException(e5.toString());
                    }
                } else {
                    throw new InvalidKeySpecException("Unknown key specification: " + keySpec + ".");
                }
            case 3:
                if (keySpec instanceof X509EncodedKeySpec) {
                    try {
                        return new BCLMSPublicKey(OooOOO.OooO0OO(((X509EncodedKeySpec) keySpec).getEncoded()));
                    } catch (Exception e6) {
                        throw new InvalidKeySpecException(e6.toString(), e6);
                    }
                } else {
                    throw new InvalidKeySpecException("unknown key specification: " + keySpec + ".");
                }
            case 4:
                if (keySpec instanceof X509EncodedKeySpec) {
                    try {
                        return new BCNHPublicKey(OooOOO.OooO0OO(((X509EncodedKeySpec) keySpec).getEncoded()));
                    } catch (Exception e7) {
                        throw new InvalidKeySpecException(e7.toString());
                    }
                } else {
                    throw new InvalidKeySpecException("Unknown key specification: " + keySpec + ".");
                }
            case 5:
                if (keySpec instanceof X509EncodedKeySpec) {
                    try {
                        return new BCPicnicPublicKey(OooOOO.OooO0OO(((X509EncodedKeySpec) keySpec).getEncoded()));
                    } catch (Exception e8) {
                        throw new InvalidKeySpecException(e8.toString());
                    }
                } else {
                    throw new InvalidKeySpecException("Unknown key specification: " + keySpec + ".");
                }
            case 6:
                if (keySpec instanceof X509EncodedKeySpec) {
                    try {
                        return new BCqTESLAPublicKey(OooOOO.OooO0OO(((X509EncodedKeySpec) keySpec).getEncoded()));
                    } catch (Exception e9) {
                        throw new InvalidKeySpecException(e9.toString());
                    }
                } else {
                    throw new InvalidKeySpecException("Unknown key specification: " + keySpec + ".");
                }
            case 7:
                if (keySpec instanceof X509EncodedKeySpec) {
                    try {
                        return new BCSphincs256PublicKey(OooOOO.OooO0OO(((X509EncodedKeySpec) keySpec).getEncoded()));
                    } catch (Exception e10) {
                        throw new InvalidKeySpecException(e10.toString());
                    }
                } else {
                    throw new InvalidKeySpecException("Unknown key specification: " + keySpec + ".");
                }
            case 8:
                if (keySpec instanceof C8889OooO0Oo) {
                    return new BCRainbowPublicKey((C8889OooO0Oo) keySpec);
                }
                if (keySpec instanceof X509EncodedKeySpec) {
                    try {
                        return Wja3o2vx62(OooOOO.OooO0OO(((X509EncodedKeySpec) keySpec).getEncoded()));
                    } catch (Exception e11) {
                        throw new InvalidKeySpecException(e11.toString());
                    }
                } else {
                    throw new InvalidKeySpecException("Unknown key specification: " + keySpec + ".");
                }
            case 9:
                if (keySpec instanceof X509EncodedKeySpec) {
                    try {
                        return new BCSPHINCSPlusPublicKey(OooOOO.OooO0OO(((X509EncodedKeySpec) keySpec).getEncoded()));
                    } catch (Exception e12) {
                        throw new InvalidKeySpecException(e12.toString());
                    }
                } else {
                    throw new InvalidKeySpecException("Unknown key specification: " + keySpec + ".");
                }
            case 10:
                if (keySpec instanceof X509EncodedKeySpec) {
                    try {
                        return new BCXMSSPublicKey(OooOOO.OooO0OO(((X509EncodedKeySpec) keySpec).getEncoded()));
                    } catch (Exception e13) {
                        throw new InvalidKeySpecException(e13.toString());
                    }
                } else {
                    throw new InvalidKeySpecException("unknown key specification: " + keySpec + ".");
                }
            default:
                if (keySpec instanceof X509EncodedKeySpec) {
                    try {
                        return new BCXMSSMTPublicKey(OooOOO.OooO0OO(((X509EncodedKeySpec) keySpec).getEncoded()));
                    } catch (Exception e14) {
                        throw new InvalidKeySpecException(e14.toString());
                    }
                } else {
                    throw new InvalidKeySpecException("unknown key specification: " + keySpec + ".");
                }
        }
    }

    public final KeySpec engineGetKeySpec(Key key, Class cls) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return null;
            case 1:
                return null;
            case 2:
                if (key instanceof BCFalconPrivateKey) {
                    if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new PKCS8EncodedKeySpec(key.getEncoded());
                    }
                } else if (!(key instanceof BCFalconPublicKey)) {
                    throw new InvalidKeySpecException("Unsupported key type: " + key.getClass() + ".");
                } else if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                    return new X509EncodedKeySpec(key.getEncoded());
                }
                throw new InvalidKeySpecException(C0810OooO0o.OooO00o(cls, "Unknown key specification: ", "."));
            case 3:
                if (key instanceof BCLMSPrivateKey) {
                    if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new PKCS8EncodedKeySpec(key.getEncoded());
                    }
                } else if (!(key instanceof BCLMSPublicKey)) {
                    throw new InvalidKeySpecException("unsupported key type: " + key.getClass() + ".");
                } else if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                    return new X509EncodedKeySpec(key.getEncoded());
                }
                throw new InvalidKeySpecException(C0810OooO0o.OooO00o(cls, "unknown key specification: ", "."));
            case 4:
                if (key instanceof BCNHPrivateKey) {
                    if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new PKCS8EncodedKeySpec(key.getEncoded());
                    }
                } else if (!(key instanceof BCNHPublicKey)) {
                    throw new InvalidKeySpecException("Unsupported key type: " + key.getClass() + ".");
                } else if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                    return new X509EncodedKeySpec(key.getEncoded());
                }
                throw new InvalidKeySpecException(C0810OooO0o.OooO00o(cls, "Unknown key specification: ", "."));
            case 5:
                if (key instanceof BCPicnicPrivateKey) {
                    if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new PKCS8EncodedKeySpec(key.getEncoded());
                    }
                } else if (!(key instanceof BCPicnicPublicKey)) {
                    throw new InvalidKeySpecException("Unsupported key type: " + key.getClass() + ".");
                } else if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                    return new X509EncodedKeySpec(key.getEncoded());
                }
                throw new InvalidKeySpecException(C0810OooO0o.OooO00o(cls, "Unknown key specification: ", "."));
            case 6:
                if (key instanceof BCqTESLAPrivateKey) {
                    if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new PKCS8EncodedKeySpec(key.getEncoded());
                    }
                } else if (!(key instanceof BCqTESLAPublicKey)) {
                    throw new InvalidKeySpecException("Unsupported key type: " + key.getClass() + ".");
                } else if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                    return new X509EncodedKeySpec(key.getEncoded());
                }
                throw new InvalidKeySpecException(C0810OooO0o.OooO00o(cls, "Unknown key specification: ", "."));
            case 7:
                if (key instanceof BCSphincs256PrivateKey) {
                    if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new PKCS8EncodedKeySpec(key.getEncoded());
                    }
                } else if (!(key instanceof BCSphincs256PublicKey)) {
                    throw new InvalidKeySpecException("Unsupported key type: " + key.getClass() + ".");
                } else if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                    return new X509EncodedKeySpec(key.getEncoded());
                }
                throw new InvalidKeySpecException(C0810OooO0o.OooO00o(cls, "Unknown key specification: ", "."));
            case 8:
                if (key instanceof BCRainbowPrivateKey) {
                    if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new PKCS8EncodedKeySpec(key.getEncoded());
                    }
                    if (OooO0OO.class.isAssignableFrom(cls)) {
                        BCRainbowPrivateKey bCRainbowPrivateKey = (BCRainbowPrivateKey) key;
                        return new OooO0OO(bCRainbowPrivateKey.getInvA1(), bCRainbowPrivateKey.getB1(), bCRainbowPrivateKey.getInvA2(), bCRainbowPrivateKey.getB2(), bCRainbowPrivateKey.getVi(), bCRainbowPrivateKey.getLayers());
                    }
                } else if (!(key instanceof BCRainbowPublicKey)) {
                    throw new InvalidKeySpecException("Unsupported key type: " + key.getClass() + ".");
                } else if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                    return new X509EncodedKeySpec(key.getEncoded());
                } else {
                    if (C8889OooO0Oo.class.isAssignableFrom(cls)) {
                        BCRainbowPublicKey bCRainbowPublicKey = (BCRainbowPublicKey) key;
                        return new C8889OooO0Oo(bCRainbowPublicKey.getDocLength(), bCRainbowPublicKey.getCoeffQuadratic(), bCRainbowPublicKey.getCoeffSingular(), bCRainbowPublicKey.getCoeffScalar());
                    }
                }
                throw new InvalidKeySpecException(C0810OooO0o.OooO00o(cls, "Unknown key specification: ", "."));
            case 9:
                if (key instanceof BCSPHINCSPlusPrivateKey) {
                    if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new PKCS8EncodedKeySpec(key.getEncoded());
                    }
                } else if (!(key instanceof BCSPHINCSPlusPublicKey)) {
                    throw new InvalidKeySpecException("Unsupported key type: " + key.getClass() + ".");
                } else if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                    return new X509EncodedKeySpec(key.getEncoded());
                }
                throw new InvalidKeySpecException(C0810OooO0o.OooO00o(cls, "Unknown key specification: ", "."));
            case 10:
                if (key instanceof BCXMSSPrivateKey) {
                    if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new PKCS8EncodedKeySpec(key.getEncoded());
                    }
                } else if (!(key instanceof BCXMSSPublicKey)) {
                    throw new InvalidKeySpecException("unsupported key type: " + key.getClass() + ".");
                } else if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                    return new X509EncodedKeySpec(key.getEncoded());
                }
                throw new InvalidKeySpecException(C0810OooO0o.OooO00o(cls, "unknown key specification: ", "."));
            default:
                if (key instanceof BCXMSSMTPrivateKey) {
                    if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                        return new PKCS8EncodedKeySpec(key.getEncoded());
                    }
                } else if (!(key instanceof BCXMSSMTPublicKey)) {
                    throw new InvalidKeySpecException("unsupported key type: " + key.getClass() + ".");
                } else if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                    return new X509EncodedKeySpec(key.getEncoded());
                }
                throw new InvalidKeySpecException(C0810OooO0o.OooO00o(cls, "unknown key specification: ", "."));
        }
    }

    public final Key engineTranslateKey(Key key) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return null;
            case 1:
                return null;
            case 2:
                if ((key instanceof BCFalconPrivateKey) || (key instanceof BCFalconPublicKey)) {
                    return key;
                }
                throw new InvalidKeyException("Unsupported key type");
            case 3:
                if ((key instanceof BCLMSPrivateKey) || (key instanceof BCLMSPublicKey)) {
                    return key;
                }
                throw new InvalidKeyException("unsupported key type");
            case 4:
                if ((key instanceof BCNHPrivateKey) || (key instanceof BCNHPublicKey)) {
                    return key;
                }
                throw new InvalidKeyException("Unsupported key type");
            case 5:
                if ((key instanceof BCPicnicPrivateKey) || (key instanceof BCPicnicPublicKey)) {
                    return key;
                }
                throw new InvalidKeyException("Unsupported key type");
            case 6:
                if ((key instanceof BCqTESLAPrivateKey) || (key instanceof BCqTESLAPublicKey)) {
                    return key;
                }
                throw new InvalidKeyException("Unsupported key type");
            case 7:
                if ((key instanceof BCSphincs256PrivateKey) || (key instanceof BCSphincs256PublicKey)) {
                    return key;
                }
                throw new InvalidKeyException("Unsupported key type");
            case 8:
                if ((key instanceof BCRainbowPrivateKey) || (key instanceof BCRainbowPublicKey)) {
                    return key;
                }
                throw new InvalidKeyException("Unsupported key type");
            case 9:
                if ((key instanceof BCSPHINCSPlusPrivateKey) || (key instanceof BCSPHINCSPlusPublicKey)) {
                    return key;
                }
                throw new InvalidKeyException("Unsupported key type");
            case 10:
                if ((key instanceof BCXMSSPrivateKey) || (key instanceof BCXMSSPublicKey)) {
                    return key;
                }
                throw new InvalidKeyException("unsupported key type");
            default:
                if ((key instanceof BCXMSSMTPrivateKey) || (key instanceof BCXMSSMTPublicKey)) {
                    return key;
                }
                throw new InvalidKeyException("unsupported key type");
        }
    }
}
