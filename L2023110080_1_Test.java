import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Solution1类的综合测试用例
 * 测试策略：等价类划分 + 边界值分析 + 异常测试
 *
 * 测试覆盖范围：
 * - 正数、负数、零的各类组合
 * - 有限小数、循环小数、整数结果
 * - 边界值：最大最小值、特殊值
 * - 异常情况：除数为零
 * - 复杂情况：混合小数、长循环节
 */
public class L221220341_1_Test {

    private Solution1 solution = new Solution1();

    // ==================== 基本功能测试 ====================

    /**
     * 测试有限小数转换
     * 用例描述：分母是2的幂次方，结果应为有限小数
     * 预期结果：精确的有限小数表示
     */
    @Test
    public void testFiniteDecimal() {
        assertEquals("0.5", solution.fractionToDecimal(1, 2));
        assertEquals("0.25", solution.fractionToDecimal(1, 4));
        assertEquals("0.125", solution.fractionToDecimal(1, 8));
    }

    /**
     * 测试整数结果
     * 用例描述：分子能被分母整除的情况
     * 预期结果：返回整数字符串，无小数点
     */
    @Test
    public void testIntegerResult() {
        assertEquals("2", solution.fractionToDecimal(2, 1));
        assertEquals("2", solution.fractionToDecimal(4, 2));
        assertEquals("1", solution.fractionToDecimal(3, 3));
    }

    // ==================== 循环小数测试 ====================

    /**
     * 测试简单循环小数
     * 用例描述：分母包含非2、5的质因数，产生循环小数
     * 预期结果：正确识别循环节并用括号标注
     */
    @Test
    public void testRepeatingDecimal() {
        assertEquals("0.(012)", solution.fractionToDecimal(4, 333));  // 3位循环节
        assertEquals("0.(3)", solution.fractionToDecimal(1, 3));      // 1位循环节
        assertEquals("0.(142857)", solution.fractionToDecimal(1, 7)); // 6位循环节
    }

    /**
     * 测试混合循环小数
     * 用例描述：小数部分既有非循环部分也有循环部分
     * 预期结果：正确识别非循环部分和循环部分
     */
    @Test
    public void testComplexRepeating() {
        assertEquals("0.1(6)", solution.fractionToDecimal(1, 6));     // 1位非循环 + 1位循环
        assertEquals("0.0(45)", solution.fractionToDecimal(1, 22));   // 1位非循环 + 2位循环
    }

    // ==================== 符号处理测试 ====================

    /**
     * 测试负数处理
     * 用例描述：各种正负号组合的情况
     * 预期结果：正确处理符号，负负得正，正负得负
     */
    @Test
    public void testNegativeNumbers() {
        // 正负组合
        assertEquals("-0.5", solution.fractionToDecimal(-1, 2));
        assertEquals("-0.5", solution.fractionToDecimal(1, -2));
        // 负负得正
        assertEquals("0.5", solution.fractionToDecimal(-1, -2));
        // 整数结果的负数
        assertEquals("-2", solution.fractionToDecimal(-4, 2));
    }

    // ==================== 边界情况测试 ====================

    /**
     * 测试零被除数
     * 用例描述：分子为0的各种情况
     * 预期结果：返回"0"，忽略分母的正负（除0外）
     */
    @Test
    public void testZeroNumerator() {
        assertEquals("0", solution.fractionToDecimal(0, 5));
        assertEquals("0", solution.fractionToDecimal(0, -3));
        assertEquals("0", solution.fractionToDecimal(0, Integer.MAX_VALUE));
    }

    /**
     * 测试整数边界值
     * 用例描述：Integer.MIN_VALUE 和 Integer.MAX_VALUE
     * 预期结果：正确处理不会溢出，返回正确结果
     */
    @Test
    public void testBoundaryValues() {
        // 最小整数的测试
        assertEquals("-2147483648", solution.fractionToDecimal(Integer.MIN_VALUE, 1));
        assertEquals("0", solution.fractionToDecimal(0, Integer.MIN_VALUE));

        // 最大整数的测试
        assertEquals("2147483647", solution.fractionToDecimal(Integer.MAX_VALUE, 1));

        // 边界值的自除
        assertEquals("1", solution.fractionToDecimal(Integer.MIN_VALUE, Integer.MIN_VALUE));
        assertEquals("1", solution.fractionToDecimal(Integer.MAX_VALUE, Integer.MAX_VALUE));
    }

    // ==================== 异常情况测试 ====================

    /**
     * 测试除数为零异常
     * 用例描述：分母为0的情况
     * 预期结果：抛出IllegalArgumentException异常
     */
    @Test(expected = IllegalArgumentException.class)
    public void testDivideByZero() {
        solution.fractionToDecimal(1, 0);
    }

    /**
     * 测试除数为零异常的不同情况
     * 用例描述：分子也为0的情况
     * 预期结果：同样抛出异常，因为0/0在数学上未定义
     */
    @Test(expected = IllegalArgumentException.class)
    public void testDivideByZeroWithZeroNumerator() {
        solution.fractionToDecimal(0, 0);
    }

    // ==================== 综合情况测试 ====================

    /**
     * 测试混合数字（包含整数和小数部分）
     * 用例描述：分子大于分母的情况
     * 预期结果：正确显示整数部分和小数部分
     */
    @Test
    public void testMixedNumbers() {
        assertEquals("2.5", solution.fractionToDecimal(5, 2));        // 正数混合小数
        assertEquals("-3.(3)", solution.fractionToDecimal(-10, 3));   // 负数循环小数
        assertEquals("1.75", solution.fractionToDecimal(7, 4));       // 正数有限小数
        assertEquals("-2.25", solution.fractionToDecimal(-9, 4));     // 负数有限小数
    }

    /**
     * 测试长循环节
     * 用例描述：分母为质数，产生较长循环节
     * 预期结果：正确识别并标注整个循环节
     */
    @Test
    public void testLongRepeatingSequence() {
        assertEquals("0.(0588235294117647)", solution.fractionToDecimal(1, 17)); // 16位循环节
    }
}