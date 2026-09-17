
package com.linkedin.avro.fastserde.generated.deserialization.AVRO_1_11;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import com.linkedin.avro.fastserde.FastDeserializer;
import com.linkedin.avro.fastserde.customized.DatumReaderCustomization;
import com.linkedin.avro.fastserde.generated.avro.NestedArrayEnum;
import com.linkedin.avro.fastserde.generated.avro.NestedArrayFixed;
import com.linkedin.avro.fastserde.generated.avro.NestedEnumArrayTest;
import com.linkedin.avroutil1.Enums;
import org.apache.avro.Schema;
import org.apache.avro.generic.GenericArray;
import org.apache.avro.generic.GenericFixed;
import org.apache.avro.io.Decoder;
import org.apache.avro.util.Utf8;

public class NestedEnumArrayTest_SpecificDeserializer_1534262456_1534262456
    implements FastDeserializer<NestedEnumArrayTest>
{

    private final Schema readerSchema;

    public NestedEnumArrayTest_SpecificDeserializer_1534262456_1534262456(Schema readerSchema) {
        this.readerSchema = readerSchema;
    }

    public NestedEnumArrayTest deserialize(NestedEnumArrayTest reuse, Decoder decoder, DatumReaderCustomization customization)
        throws IOException
    {
        return deserializeNestedEnumArrayTest0((reuse), (decoder), (customization));
    }

    public NestedEnumArrayTest deserializeNestedEnumArrayTest0(Object reuse, Decoder decoder, DatumReaderCustomization customization)
        throws IOException
    {
        NestedEnumArrayTest nestedEnumArrayTest0;
        if ((reuse)!= null) {
            nestedEnumArrayTest0 = ((NestedEnumArrayTest)(reuse));
        } else {
            nestedEnumArrayTest0 = new NestedEnumArrayTest();
        }
        List<List<NestedArrayEnum>> nestedEnumArray0 = null;
        long chunkLen0 = (decoder.readArrayStart());
        Object oldArray0 = nestedEnumArrayTest0 .get(0);
        if (oldArray0 instanceof List) {
            nestedEnumArray0 = ((List) oldArray0);
            if (nestedEnumArray0 instanceof GenericArray) {
                ((GenericArray) nestedEnumArray0).reset();
            } else {
                nestedEnumArray0 .clear();
            }
        } else {
            nestedEnumArray0 = new ArrayList<List<NestedArrayEnum>>(((int) chunkLen0));
        }
        while (chunkLen0 > 0) {
            for (int counter0 = 0; (counter0 <chunkLen0); counter0 ++) {
                Object nestedEnumArrayArrayElementReuseVar0 = null;
                if (oldArray0 instanceof GenericArray) {
                    nestedEnumArrayArrayElementReuseVar0 = ((GenericArray) oldArray0).peek();
                }
                List<NestedArrayEnum> nestedEnumArrayElem0 = null;
                long chunkLen1 = (decoder.readArrayStart());
                if (nestedEnumArrayArrayElementReuseVar0 instanceof List) {
                    nestedEnumArrayElem0 = ((List) nestedEnumArrayArrayElementReuseVar0);
                    if (nestedEnumArrayElem0 instanceof GenericArray) {
                        ((GenericArray) nestedEnumArrayElem0).reset();
                    } else {
                        nestedEnumArrayElem0 .clear();
                    }
                } else {
                    nestedEnumArrayElem0 = new ArrayList<NestedArrayEnum>(((int) chunkLen1));
                }
                while (chunkLen1 > 0) {
                    for (int counter1 = 0; (counter1 <chunkLen1); counter1 ++) {
                        nestedEnumArrayElem0 .add(Enums.getConstant(NestedArrayEnum.class, (decoder.readEnum())));
                    }
                    chunkLen1 = (decoder.arrayNext());
                }
                nestedEnumArray0 .add(nestedEnumArrayElem0);
            }
            chunkLen0 = (decoder.arrayNext());
        }
        nestedEnumArrayTest0 .put(0, nestedEnumArray0);
        populate_NestedEnumArrayTest0((nestedEnumArrayTest0), (customization), (decoder));
        populate_NestedEnumArrayTest1((nestedEnumArrayTest0), (customization), (decoder));
        return nestedEnumArrayTest0;
    }

    private void populate_NestedEnumArrayTest0(NestedEnumArrayTest nestedEnumArrayTest0, DatumReaderCustomization customization, Decoder decoder)
        throws IOException
    {
        List<List<List<NestedArrayEnum>>> tripleNestedEnumArray0 = null;
        long chunkLen2 = (decoder.readArrayStart());
        Object oldArray1 = nestedEnumArrayTest0 .get(1);
        if (oldArray1 instanceof List) {
            tripleNestedEnumArray0 = ((List) oldArray1);
            if (tripleNestedEnumArray0 instanceof GenericArray) {
                ((GenericArray) tripleNestedEnumArray0).reset();
            } else {
                tripleNestedEnumArray0 .clear();
            }
        } else {
            tripleNestedEnumArray0 = new ArrayList<List<List<NestedArrayEnum>>>(((int) chunkLen2));
        }
        while (chunkLen2 > 0) {
            for (int counter2 = 0; (counter2 <chunkLen2); counter2 ++) {
                Object tripleNestedEnumArrayArrayElementReuseVar0 = null;
                if (oldArray1 instanceof GenericArray) {
                    tripleNestedEnumArrayArrayElementReuseVar0 = ((GenericArray) oldArray1).peek();
                }
                List<List<NestedArrayEnum>> tripleNestedEnumArrayElem0 = null;
                long chunkLen3 = (decoder.readArrayStart());
                if (tripleNestedEnumArrayArrayElementReuseVar0 instanceof List) {
                    tripleNestedEnumArrayElem0 = ((List) tripleNestedEnumArrayArrayElementReuseVar0);
                    if (tripleNestedEnumArrayElem0 instanceof GenericArray) {
                        ((GenericArray) tripleNestedEnumArrayElem0).reset();
                    } else {
                        tripleNestedEnumArrayElem0 .clear();
                    }
                } else {
                    tripleNestedEnumArrayElem0 = new ArrayList<List<NestedArrayEnum>>(((int) chunkLen3));
                }
                while (chunkLen3 > 0) {
                    for (int counter3 = 0; (counter3 <chunkLen3); counter3 ++) {
                        Object tripleNestedEnumArrayElemArrayElementReuseVar0 = null;
                        if (tripleNestedEnumArrayArrayElementReuseVar0 instanceof GenericArray) {
                            tripleNestedEnumArrayElemArrayElementReuseVar0 = ((GenericArray) tripleNestedEnumArrayArrayElementReuseVar0).peek();
                        }
                        List<NestedArrayEnum> tripleNestedEnumArrayElemElem0 = null;
                        long chunkLen4 = (decoder.readArrayStart());
                        if (tripleNestedEnumArrayElemArrayElementReuseVar0 instanceof List) {
                            tripleNestedEnumArrayElemElem0 = ((List) tripleNestedEnumArrayElemArrayElementReuseVar0);
                            if (tripleNestedEnumArrayElemElem0 instanceof GenericArray) {
                                ((GenericArray) tripleNestedEnumArrayElemElem0).reset();
                            } else {
                                tripleNestedEnumArrayElemElem0 .clear();
                            }
                        } else {
                            tripleNestedEnumArrayElemElem0 = new ArrayList<NestedArrayEnum>(((int) chunkLen4));
                        }
                        while (chunkLen4 > 0) {
                            for (int counter4 = 0; (counter4 <chunkLen4); counter4 ++) {
                                tripleNestedEnumArrayElemElem0 .add(Enums.getConstant(NestedArrayEnum.class, (decoder.readEnum())));
                            }
                            chunkLen4 = (decoder.arrayNext());
                        }
                        tripleNestedEnumArrayElem0 .add(tripleNestedEnumArrayElemElem0);
                    }
                    chunkLen3 = (decoder.arrayNext());
                }
                tripleNestedEnumArray0 .add(tripleNestedEnumArrayElem0);
            }
            chunkLen2 = (decoder.arrayNext());
        }
        nestedEnumArrayTest0 .put(1, tripleNestedEnumArray0);
        Map<Utf8, List<List<NestedArrayEnum>>> nestedEnumArrayInMap0 = null;
        long chunkLen5 = (decoder.readMapStart());
        if (chunkLen5 > 0) {
            nestedEnumArrayInMap0 = ((Map)(customization).getNewMapOverrideFunc().apply(nestedEnumArrayTest0 .get(2), ((int) chunkLen5)));
            do {
                for (int counter5 = 0; (counter5 <chunkLen5); counter5 ++) {
                    Utf8 key0 = (decoder.readString(null));
                    List<List<NestedArrayEnum>> nestedEnumArrayInMapValue0 = null;
                    long chunkLen6 = (decoder.readArrayStart());
                    if (null instanceof List) {
                        nestedEnumArrayInMapValue0 = ((List) null);
                        if (nestedEnumArrayInMapValue0 instanceof GenericArray) {
                            ((GenericArray) nestedEnumArrayInMapValue0).reset();
                        } else {
                            nestedEnumArrayInMapValue0 .clear();
                        }
                    } else {
                        nestedEnumArrayInMapValue0 = new ArrayList<List<NestedArrayEnum>>(((int) chunkLen6));
                    }
                    while (chunkLen6 > 0) {
                        for (int counter6 = 0; (counter6 <chunkLen6); counter6 ++) {
                            Object nestedEnumArrayInMapValueArrayElementReuseVar0 = null;
                            if (null instanceof GenericArray) {
                                nestedEnumArrayInMapValueArrayElementReuseVar0 = ((GenericArray) null).peek();
                            }
                            List<NestedArrayEnum> nestedEnumArrayInMapValueElem0 = null;
                            long chunkLen7 = (decoder.readArrayStart());
                            if (nestedEnumArrayInMapValueArrayElementReuseVar0 instanceof List) {
                                nestedEnumArrayInMapValueElem0 = ((List) nestedEnumArrayInMapValueArrayElementReuseVar0);
                                if (nestedEnumArrayInMapValueElem0 instanceof GenericArray) {
                                    ((GenericArray) nestedEnumArrayInMapValueElem0).reset();
                                } else {
                                    nestedEnumArrayInMapValueElem0 .clear();
                                }
                            } else {
                                nestedEnumArrayInMapValueElem0 = new ArrayList<NestedArrayEnum>(((int) chunkLen7));
                            }
                            while (chunkLen7 > 0) {
                                for (int counter7 = 0; (counter7 <chunkLen7); counter7 ++) {
                                    nestedEnumArrayInMapValueElem0 .add(Enums.getConstant(NestedArrayEnum.class, (decoder.readEnum())));
                                }
                                chunkLen7 = (decoder.arrayNext());
                            }
                            nestedEnumArrayInMapValue0 .add(nestedEnumArrayInMapValueElem0);
                        }
                        chunkLen6 = (decoder.arrayNext());
                    }
                    nestedEnumArrayInMap0 .put(key0, nestedEnumArrayInMapValue0);
                }
                chunkLen5 = (decoder.mapNext());
            } while (chunkLen5 > 0);
        } else {
            nestedEnumArrayInMap0 = ((Map)(customization).getNewMapOverrideFunc().apply(nestedEnumArrayTest0 .get(2), 0));
        }
        nestedEnumArrayTest0 .put(2, nestedEnumArrayInMap0);
    }

    private void populate_NestedEnumArrayTest1(NestedEnumArrayTest nestedEnumArrayTest0, DatumReaderCustomization customization, Decoder decoder)
        throws IOException
    {
        List<List<GenericFixed>> nestedFixedArray0 = null;
        long chunkLen8 = (decoder.readArrayStart());
        Object oldArray2 = nestedEnumArrayTest0 .get(3);
        if (oldArray2 instanceof List) {
            nestedFixedArray0 = ((List) oldArray2);
            if (nestedFixedArray0 instanceof GenericArray) {
                ((GenericArray) nestedFixedArray0).reset();
            } else {
                nestedFixedArray0 .clear();
            }
        } else {
            nestedFixedArray0 = new ArrayList<List<GenericFixed>>(((int) chunkLen8));
        }
        while (chunkLen8 > 0) {
            for (int counter8 = 0; (counter8 <chunkLen8); counter8 ++) {
                Object nestedFixedArrayArrayElementReuseVar0 = null;
                if (oldArray2 instanceof GenericArray) {
                    nestedFixedArrayArrayElementReuseVar0 = ((GenericArray) oldArray2).peek();
                }
                List<GenericFixed> nestedFixedArrayElem0 = null;
                long chunkLen9 = (decoder.readArrayStart());
                if (nestedFixedArrayArrayElementReuseVar0 instanceof List) {
                    nestedFixedArrayElem0 = ((List) nestedFixedArrayArrayElementReuseVar0);
                    if (nestedFixedArrayElem0 instanceof GenericArray) {
                        ((GenericArray) nestedFixedArrayElem0).reset();
                    } else {
                        nestedFixedArrayElem0 .clear();
                    }
                } else {
                    nestedFixedArrayElem0 = new ArrayList<GenericFixed>(((int) chunkLen9));
                }
                while (chunkLen9 > 0) {
                    for (int counter9 = 0; (counter9 <chunkLen9); counter9 ++) {
                        Object nestedFixedArrayElemArrayElementReuseVar0 = null;
                        if (nestedFixedArrayArrayElementReuseVar0 instanceof GenericArray) {
                            nestedFixedArrayElemArrayElementReuseVar0 = ((GenericArray) nestedFixedArrayArrayElementReuseVar0).peek();
                        }
                        byte[] nestedArrayFixed0;
                        Object oldFixed0 = nestedFixedArrayElemArrayElementReuseVar0;
                        if ((oldFixed0 instanceof GenericFixed)&&(((GenericFixed) oldFixed0).bytes().length == (2))) {
                            nestedArrayFixed0 = ((GenericFixed) oldFixed0).bytes();
                        } else {
                            nestedArrayFixed0 = ( new byte[2]);
                        }
                        decoder.readFixed(nestedArrayFixed0);
                        NestedArrayFixed nestedArrayFixed1 = new NestedArrayFixed();
                        nestedArrayFixed1.bytes(nestedArrayFixed0);
                        nestedFixedArrayElem0 .add(nestedArrayFixed1);
                    }
                    chunkLen9 = (decoder.arrayNext());
                }
                nestedFixedArray0 .add(nestedFixedArrayElem0);
            }
            chunkLen8 = (decoder.arrayNext());
        }
        nestedEnumArrayTest0 .put(3, nestedFixedArray0);
    }

}
